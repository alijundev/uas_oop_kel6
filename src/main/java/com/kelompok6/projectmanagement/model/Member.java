package com.kelompok6.projectmanagement.model;

public class Member {
    private int id;
    private String name;
    private String username;
    private String role;

    public Member() {}

    public Member(int id, String name, String username, String role) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.role = role;
    }

    public Member(String name, String username, String role) {
        this.name = name;
        this.username = username;
        this.role = role;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Tugas Jesita Aprimesti untuk mengimplementasikan logika metode ini
    public void updateInfo(String name, String role) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        if (role != null && !role.trim().isEmpty()) {
            this.role = role;
        }
    }

    @Override
    public String toString() {
        return "Member{id=" + id + ", name='" + name + "', username='" + username + "', role='" + role + "'}";
    }
}
