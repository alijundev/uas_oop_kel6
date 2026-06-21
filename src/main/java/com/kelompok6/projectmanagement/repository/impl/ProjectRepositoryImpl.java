package com.kelompok6.projectmanagement.repository.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.kelompok6.projectmanagement.config.DatabaseConfig;
import com.kelompok6.projectmanagement.model.Member;
import com.kelompok6.projectmanagement.model.Project;
import com.kelompok6.projectmanagement.repository.ProjectRepository;

public class ProjectRepositoryImpl implements ProjectRepository {

    @Override
    public Project findById(int id) {
        String sql = "SELECT * FROM projects WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Project project = mapRowToProject(rs);
                    project.setMembers(getProjectMembers(id));
                    return project;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Project> findAll() {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Project p = mapRowToProject(rs);
                p.setMembers(getProjectMembers(p.getId()));
                projects.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return projects;
    }

    @Override
    public void save(Project project) {
        if (project.getId() > 0) {
            // Update
            String sql = "UPDATE projects SET name = ?, description = ? WHERE id = ?";
            try (Connection conn = DatabaseConfig.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, project.getName());
                ps.setString(2, project.getDescription());
                ps.setInt(3, project.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // Insert
            String sql = "INSERT INTO projects (name, description) VALUES (?, ?)";
            try (Connection conn = DatabaseConfig.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, project.getName());
                ps.setString(2, project.getDescription());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        project.setId(rs.getInt(1));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM projects WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addMemberToProject(int projectId, int memberId, String projectRole) {
        String sql = "INSERT INTO project_members (project_id, member_id, project_role) VALUES (?, ?, ?)"
                   + " ON DUPLICATE KEY UPDATE project_role = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, projectId);
            ps.setInt(2, memberId);
            ps.setString(3, projectRole);
            ps.setString(4, projectRole);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void removeMemberFromProject(int projectId, int memberId) {
        String sql = "DELETE FROM project_members WHERE project_id = ? AND member_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, projectId);
            ps.setInt(2, memberId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Member> getProjectMembers(int projectId) {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT m.*, pm.project_role FROM members m " +
                     "JOIN project_members pm ON m.id = pm.member_id " +
                     "WHERE pm.project_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, projectId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // We can map members, and override role to project_role if needed
                    Member m = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("project_role") // using project specific role
                    );
                    members.add(m);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return members;
    }

    private Project mapRowToProject(ResultSet rs) throws SQLException {
        return new Project(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("description")
        );
    }
}
