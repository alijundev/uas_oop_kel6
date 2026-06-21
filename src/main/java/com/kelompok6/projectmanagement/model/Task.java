package com.kelompok6.projectmanagement.model;

import java.sql.Date;

public class Task {
    private int id;
    private int projectId;
    private int assignedMemberId;
    private String title;
    private String description;
    private Date deadline;
    private String status; // 'TODO', 'IN_PROGRESS', 'DONE'

    public Task() {}

    public Task(int id, int projectId, int assignedMemberId, String title, String description, Date deadline, String status) {
        this.id = id;
        this.projectId = projectId;
        this.assignedMemberId = assignedMemberId;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
    }

    public Task(int projectId, int assignedMemberId, String title, String description, Date deadline, String status) {
        this.projectId = projectId;
        this.assignedMemberId = assignedMemberId;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public int getAssignedMemberId() {
        return assignedMemberId;
    }

    public void setAssignedMemberId(int assignedMemberId) {
        this.assignedMemberId = assignedMemberId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Tugas Sulfikar untuk mengimplementasikan logika metode ini
    public void updateStatus(String newStatus) {
        // TODO[x]: Implementasi logika updateStatus oleh Sulfikar
        // System.out.println("Tugas Sulfikar: Implementasikan updateStatus() di kelas Task.");
        if (newStatus.equals("TODO") || newStatus.equals("IN_PROGRESS") || newStatus.equals("DONE")) {
            this.status = newStatus;
            System.out.println("[INFO] Status tugas '" + this.title + "' diubah menjadi: " + newStatus);
        } else {
            System.out.println("[ERROR] Status baru tidak valid! Gunakan: TODO, IN_PROGRESS, atau DONE.");
        }
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", projectId=" + projectId + ", assignedMemberId=" + assignedMemberId +
               ", title='" + title + "', deadline=" + deadline + ", status='" + status + "'}";
    }
}
