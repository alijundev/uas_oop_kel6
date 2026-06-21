package com.kelompok6.projectmanagement.model;

public class EmailNotification extends Notification {

    public EmailNotification() {}

    public EmailNotification(String message, Task task) {
        super(message, task);
    }

    // Tugas Sulfikar untuk mengimplementasikan logika pengiriman notifikasi email ini
    @Override
    public void sendReminder() {
        // TODO[x]: Implementasi logika sendReminder Email oleh Sulfikar
        // System.out.println("Tugas Sulfikar: Implementasikan sendReminder() EmailNotification.");
        System.out.println("\n----------------------------------------------------");
        System.out.println("📬 [NOTIFIKASI EMAIL]");
        System.out.println("Kepada ID Member   : " + this.task.getAssignedMemberId());
        System.out.println("Subjek Email       : PENGINGAT DEADLINE: " + this.task.getTitle().toUpperCase());
        System.out.println("Isi Pesan          : " + this.message);
        System.out.println("----------------------------------------------------");
    }
}
