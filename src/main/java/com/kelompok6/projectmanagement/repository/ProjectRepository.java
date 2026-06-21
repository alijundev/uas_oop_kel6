package com.kelompok6.projectmanagement.repository;

import java.util.List;
import com.kelompok6.projectmanagement.model.Member;
import com.kelompok6.projectmanagement.model.Project;

public interface ProjectRepository {
    Project findById(int id);
    List<Project> findAll();
    void save(Project project);
    void delete(int id);
    void addMemberToProject(int projectId, int memberId, String projectRole);
    void removeMemberFromProject(int projectId, int memberId);
    List<Member> getProjectMembers(int projectId);
}
