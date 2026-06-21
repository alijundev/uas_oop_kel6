package com.kelompok6.projectmanagement.model;

public abstract class Notification implements INotifiable {
    protected String message;
    protected Task task;

    public Notification() {}

    public Notification(String message, Task task) {
        this.message = message;
        this.task = task;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    // Metode sendReminder didapatkan dari interface INotifiable dan dideklarasikan abstrak di sini
    @Override
    public abstract void sendReminder();
}
