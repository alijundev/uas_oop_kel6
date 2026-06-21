package com.kelompok6.projectmanagement.model;

public class SMSNotification extends Notification {

    public SMSNotification() {}

    public SMSNotification(String message, Task task) {
        super(message, task);
    }

    // Tugas Sulfikar untuk mengimplementasikan logika pengiriman notifikasi SMS ini
    @Override
    public void sendReminder() {
        // TODO[x]: Implementasi logika sendReminder SMS oleh Sulfikar
        // System.out.println("Tugas Sulfikar: Implementasikan sendReminder() SMSNotification.");
        System.out.println("\n----------------------------------------------------");
        System.out.println("💬 [NOTIFIKASI SMS]");
        System.out.println("Penerima ID Member : " + this.task.getAssignedMemberId());
        System.out.println("Isi SMS            : " + this.message);
        System.out.println("----------------------------------------------------");
    }
}
