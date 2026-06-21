package com.kelompok6.projectmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private String description;
    private List<Member> members = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();

    public Project() {}

    public Project(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Project(String name, String description) {
        this.name = name;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    // Tugas Jesita Aprimesti untuk mengimplementasikan logika metode ini
    public void addMember(Member member) {
        // TODO: Implementasi logika addMember oleh Jesita Aprimesti
        System.out.println("Tugas Jesita Aprimesti: Implementasikan addMember() di kelas Project.");
    }

    // Tugas Jesita Aprimesti untuk mengimplementasikan logika metode ini
    public void addTask(Task task) {
        // TODO: Implementasi logika addTask oleh Jesita Aprimesti
        System.out.println("Tugas Jesita Aprimesti: Implementasikan addTask() di kelas Project.");
    }

    @Override
    public String toString() {
        return "Project{id=" + id + ", name='" + name + "', description='" + description + "'}";
    }
}
