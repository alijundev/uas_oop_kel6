package com.kelompok6.projectmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class ProjectManager {
    private List<Project> projects = new ArrayList<>();

    public ProjectManager() {}

    public ProjectManager(List<Project> projects) {
        this.projects = projects;
    }

    // Getters and Setters
    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    // Tugas Muhammad Zahran untuk mengimplementasikan logika metode ini
    public void createProject(String name, String description) {
        Project newProject = new Project(name, description);
        this.projects.add(newProject);
        System.out.println("[INFO] Project Manager membuat proyek baru: " + name);
    
    }

    // Tugas Muhammad Zahran untuk mengimplementasikan logika metode ini
    public void assignTask(Project project, Task task, Member member) {
        if (project != null && task != null && member != null) {
        // Set id penerima di task
        task.setAssignedMemberId(member.getId());
        
        // Hubungkan task ke project
        project.addTask(task);
        
        // Hubungkan member ke project jika belum bergabung
        boolean isJoined = false;
        for (Member m : project.getMembers()) {
            if (m.getId() == member.getId()) {
                isJoined = true;
                break;
            }
        }
        if (!isJoined) {
            project.addMember(member);
        }
        
        System.out.println("[INFO] Berhasil menugaskan '" + task.getTitle() + "' kepada " + member.getName());
    }

    }
}
