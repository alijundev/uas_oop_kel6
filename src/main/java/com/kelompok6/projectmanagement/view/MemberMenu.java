package com.kelompok6.projectmanagement.view;

import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

import com.kelompok6.projectmanagement.model.EmailNotification;
import com.kelompok6.projectmanagement.model.Member;
import com.kelompok6.projectmanagement.model.Notification;
import com.kelompok6.projectmanagement.model.Project;
import com.kelompok6.projectmanagement.model.SMSNotification;
import com.kelompok6.projectmanagement.model.Task;
import com.kelompok6.projectmanagement.repository.ProjectRepository;
import com.kelompok6.projectmanagement.repository.TaskRepository;
import com.kelompok6.projectmanagement.repository.impl.ProjectRepositoryImpl;
import com.kelompok6.projectmanagement.repository.impl.TaskRepositoryImpl;

public class MemberMenu {
    private final Member loggedInMember;
    private final Scanner scanner;
    private final TaskRepository taskRepository = new TaskRepositoryImpl();
    private final ProjectRepository projectRepository = new ProjectRepositoryImpl();

    public MemberMenu(Member loggedInMember, Scanner scanner) {
        this.loggedInMember = loggedInMember;
        this.scanner = scanner;
    }

    public void show() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println("                 MENU ANGGOTA                 ");
            System.out.println("==============================================");
            System.out.println("1. Tampilkan Daftar Tugas Saya");
            System.out.println("2. Update Status Tugas");
            System.out.println("3. Cek Notifikasi Pengingat Tenggat Waktu");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih opsi (1-4): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayMyTasks();
                    break;
                case "2":
                    handleUpdateTaskStatus();
                    break;
                case "3":
                    handleCheckNotifications();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("\n[ERROR] Opsi tidak valid.");
            }
        }
    }

    private void displayMyTasks() {
        System.out.println("\n------------- DAFTAR TUGAS SAYA -------------");
        List<Task> tasks = taskRepository.findByMemberId(loggedInMember.getId());
        if (tasks.isEmpty()) {
            System.out.println("Anda belum ditugaskan tugas apa pun.");
            return;
        }

        System.out.printf("%-5s | %-20s | %-20s | %-12s | %-12s\n", "ID", "Proyek", "Judul Tugas", "Tenggat Waktu", "Status");
        System.out.println("--------------------------------------------------------------------------------");
        for (Task t : tasks) {
            Project p = projectRepository.findById(t.getProjectId());
            String projectName = (p != null) ? p.getName() : "Unknown";
            System.out.printf("%-5d | %-20s | %-20s | %-12s | %-12s\n", 
                              t.getId(), projectName, t.getTitle(), t.getDeadline().toString(), t.getStatus());
        }
    }

    private void handleUpdateTaskStatus() {
        System.out.println("\n------------- UPDATE STATUS TUGAS -------------");
        List<Task> tasks = taskRepository.findByMemberId(loggedInMember.getId());
        if (tasks.isEmpty()) {
            System.out.println("[ERROR] Anda tidak memiliki tugas untuk diupdate.");
            return;
        }

        System.out.print("Masukkan ID Tugas yang ingin diupdate: ");
        String idStr = scanner.nextLine().trim();
        try {
            int taskId = Integer.parseInt(idStr);
            // Verify task belongs to this member
            Task task = null;
            for (Task t : tasks) {
                if (t.getId() == taskId) {
                    task = t;
                    break;
                }
            }

            if (task == null) {
                System.out.println("[ERROR] Tugas dengan ID " + taskId + " tidak ditemukan atau bukan milik Anda.");
                return;
            }

            System.out.println("Pilih Status Baru:");
            System.out.println("1. TODO");
            System.out.println("2. IN_PROGRESS");
            System.out.println("3. DONE");
            System.out.print("Pilih opsi (1-3): ");
            String choice = scanner.nextLine().trim();
            String newStatus;
            switch (choice) {
                case "1":
                    newStatus = "TODO";
                    break;
                case "2":
                    newStatus = "IN_PROGRESS";
                    break;
                case "3":
                    newStatus = "DONE";
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Update status dibatalkan.");
                    return;
            }

            // Call repository to save in database
            taskRepository.updateStatus(taskId, newStatus);
            // Also we can call the task's own updateStatus to trigger in-memory behavior if needed
            task.updateStatus(newStatus);

            System.out.println("[SUCCESS] Status tugas berhasil diubah menjadi " + newStatus);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] ID harus berupa angka.");
        }
    }

    private void handleCheckNotifications() {
        System.out.println("\n----------- NOTIFIKASI PENGINGAT -----------");
        List<Task> tasks = taskRepository.findByMemberId(loggedInMember.getId());
        if (tasks.isEmpty()) {
            System.out.println("Anda tidak memiliki tugas apa pun.");
            return;
        }

        LocalDate today = LocalDate.now();
        int alertCount = 0;

        for (Task t : tasks) {
            // Check only active tasks (not DONE)
            if ("DONE".equalsIgnoreCase(t.getStatus())) {
                continue;
            }

            LocalDate deadline = t.getDeadline().toLocalDate();
            long daysRemaining = ChronoUnit.DAYS.between(today, deadline);

            // Alert if deadline is within 3 days
            if (daysRemaining <= 3) {
                alertCount++;
                String msg = "Tugas '" + t.getTitle() + "' akan tenggat dalam " + daysRemaining + " hari lagi (" + t.getDeadline() + ").";
                
                System.out.println("\n[ALERT] Mendekati Tenggat Waktu!");
                
                // Menunjukkan polymorphism dengan instansiasi class anak Notification
                Notification emailNotif = new EmailNotification(msg, t);
                Notification smsNotif = new SMSNotification(msg, t);
                
                // Panggil sendReminder() - ini memicu pemanggilan metode polimorfis
                System.out.println("→ Memicu Pengingat Email:");
                emailNotif.sendReminder();
                
                System.out.println("→ Memicu Pengingat SMS:");
                smsNotif.sendReminder();
            }
        }

        if (alertCount == 0) {
            System.out.println("Bagus! Tidak ada tugas aktif yang mendekati tenggat waktu (<= 3 hari).");
        } else {
            System.out.println("\n[INFO] Total " + alertCount + " pengingat tenggat waktu telah diproses.");
        }
    }
}
