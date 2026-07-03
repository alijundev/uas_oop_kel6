package com.kelompok6.projectmanagement.model;

public class EmailNotification extends Notification {

    public EmailNotification() {}

    public EmailNotification(String message, Task task) {
        super(message, task);
    }

    @Override
    public void sendReminder() {
        System.out.println("\n----------------------------------------------------");
        System.out.println("📬 [NOTIFIKASI EMAIL]");
        System.out.println("Kepada ID Member   : " + this.task.getAssignedMemberId());
        System.out.println("Subjek Email       : PENGINGAT DEADLINE: " + this.task.getTitle().toUpperCase());
        System.out.println("Isi Pesan          : " + this.message);
        System.out.println("----------------------------------------------------");
    }
}
