package com.kelompok6.projectmanagement.view;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.kelompok6.projectmanagement.model.Member;
import com.kelompok6.projectmanagement.model.Project;
import com.kelompok6.projectmanagement.model.Task;
import com.kelompok6.projectmanagement.repository.MemberRepository;
import com.kelompok6.projectmanagement.repository.ProjectRepository;
import com.kelompok6.projectmanagement.repository.TaskRepository;
import com.kelompok6.projectmanagement.repository.impl.MemberRepositoryImpl;
import com.kelompok6.projectmanagement.repository.impl.ProjectRepositoryImpl;
import com.kelompok6.projectmanagement.repository.impl.TaskRepositoryImpl;
import com.kelompok6.projectmanagement.service.ReportService;

public class ProjectManagerMenu {
    private final Member loggedInPM;
    private final Scanner scanner;
    private final ProjectRepository projectRepository = new ProjectRepositoryImpl();
    private final MemberRepository memberRepository = new MemberRepositoryImpl();
    private final TaskRepository taskRepository = new TaskRepositoryImpl();

    public ProjectManagerMenu(Member loggedInPM, Scanner scanner) {
        this.loggedInPM = loggedInPM;
        this.scanner = scanner;
    }

    public void show() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println("            MENU PROJECT MANAGER              ");
            System.out.println("==============================================");
            System.out.println("1. Tambah Proyek Baru");
            System.out.println("2. Tampilkan Semua Proyek");
            System.out.println("3. Kelola Proyek Spesifik");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih opsi (1-4): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleCreateProject();
                    break;
                case "2":
                    displayAllProjects();
                    break;
                case "3":
                    handleManageProject();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("\n[ERROR] Opsi tidak valid.");
            }
        }
    }

    private void handleCreateProject() {
        System.out.println("\n------------- TAMBAH PROYEK -------------");
        System.out.print("Masukkan Nama Proyek: ");
        String name = scanner.nextLine().trim();
        System.out.print("Masukkan Deskripsi Proyek: ");
        String desc = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("[ERROR] Nama proyek tidak boleh kosong.");
            return;
        }

        Project project = new Project(name, desc);
        projectRepository.save(project);

        // Auto add PM to the project
        projectRepository.addMemberToProject(project.getId(), loggedInPM.getId(), "Project Manager");

        System.out.println("[SUCCESS] Proyek '" + name + "' berhasil dibuat dengan ID: " + project.getId());
    }

    private void displayAllProjects() {
        System.out.println("\n------------- DAFTAR PROYEK -------------");
        List<Project> projects = projectRepository.findAll();
        if (projects.isEmpty()) {
            System.out.println("Belum ada proyek yang terdaftar.");
            return;
        }

        System.out.printf("%-5s | %-25s | %-40s\n", "ID", "Nama Proyek", "Deskripsi");
        System.out.println("--------------------------------------------------------------------------------");
        for (Project p : projects) {
            System.out.printf("%-5d | %-25s | %-40s\n", p.getId(), p.getName(), p.getDescription());
        }
    }

    private void handleManageProject() {
        System.out.println("\n------------- KELOLA PROYEK -------------");
        System.out.print("Masukkan ID Proyek yang ingin dikelola: ");
        String idStr = scanner.nextLine().trim();

        try {
            int projectId = Integer.parseInt(idStr);
            Project project = projectRepository.findById(projectId);
            if (project == null) {
                System.out.println("[ERROR] Proyek dengan ID " + projectId + " tidak ditemukan.");
                return;
            }
            manageProjectDetailMenu(project);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] ID harus berupa angka.");
        }
    }

    private void manageProjectDetailMenu(Project project) {
        while (true) {
            // Refresh project state
            Project refreshedProject = projectRepository.findById(project.getId());
            if (refreshedProject == null) {
                System.out.println("[ERROR] Proyek telah dihapus.");
                return;
            }

            System.out.println("\n==============================================");
            System.out.println("      KELOLA PROYEK: " + refreshedProject.getName().toUpperCase());
            System.out.println("==============================================");
            System.out.println("1. Tampilkan Detail Proyek & Anggota");
            System.out.println("2. Tambahkan Anggota ke Proyek");
            System.out.println("3. Berikan Tugas ke Anggota");
            System.out.println("4. Tampilkan Laporan Progres Visual");
            System.out.println("5. Cetak Laporan Progres ke PDF (JasperReports)");
            System.out.println("6. Hapus Proyek");
            System.out.println("7. Kembali");
            System.out.print("Pilih opsi (1-7): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayProjectDetails(refreshedProject);
                    break;
                case "2":
                    handleAddMemberToProject(refreshedProject);
                    break;
                case "3":
                    handleAssignTask(refreshedProject);
                    break;
                case "4":
                    displayVisualProgress(refreshedProject);
                    break;
                case "5":
                    handlePrintPDFReport(refreshedProject);
                    break;
                case "6":
                    if (handleDeleteProject(refreshedProject)) {
                        return;
                    }
                    break;
                case "7":
                    return;
                default:
                    System.out.println("[ERROR] Opsi tidak valid.");
            }
        }
    }

    private void displayProjectDetails(Project project) {
        System.out.println("\n------------- DETAIL PROYEK -------------");
        System.out.println("ID        : " + project.getId());
        System.out.println("Nama      : " + project.getName());
        System.out.println("Deskripsi : " + project.getDescription());
        System.out.println("\n[ANGGOTA TIM]:");
        List<Member> members = project.getMembers();
        if (members.isEmpty()) {
            System.out.println("- Belum ada anggota.");
        } else {
            for (Member m : members) {
                System.out.println("  • " + m.getName() + " (@" + m.getUsername() + ") - Peran: " + m.getRole());
            }
        }

        System.out.println("\n[DAFTAR TUGAS]:");
        List<Task> tasks = taskRepository.findByProjectId(project.getId());
        if (tasks.isEmpty()) {
            System.out.println("- Belum ada tugas.");
        } else {
            System.out.printf("  %-5s | %-20s | %-15s | %-12s | %-10s\n", "ID", "Judul", "Penerima", "Deadline", "Status");
            System.out.println("  -------------------------------------------------------------------------");
            for (Task t : tasks) {
                Member assignedMember = memberRepository.findById(t.getAssignedMemberId());
                String memberName = (assignedMember != null) ? assignedMember.getName() : "Unknown";
                System.out.printf("  %-5d | %-20s | %-15s | %-12s | %-10s\n", 
                                  t.getId(), t.getTitle(), memberName, t.getDeadline().toString(), t.getStatus());
            }
        }
    }

    private void handleAddMemberToProject(Project project) {
        System.out.println("\n------------- TAMBAH ANGGOTA -------------");
        System.out.print("Masukkan Username Anggota yang ingin ditambahkan: ");
        String username = scanner.nextLine().trim();

        Member member = memberRepository.findByUsername(username);
        if (member == null) {
            System.out.println("[ERROR] Anggota dengan username '" + username + "' tidak ditemukan di sistem.");
            return;
        }

        // Check if already member
        boolean alreadyMember = false;
        for (Member m : project.getMembers()) {
            if (m.getId() == member.getId()) {
                alreadyMember = true;
                break;
            }
        }

        if (alreadyMember) {
            System.out.println("[ERROR] Anggota tersebut sudah tergabung dalam proyek.");
            return;
        }

        System.out.print("Masukkan Peran Anggota di Proyek ini (misal: UI Designer, Backend Dev): ");
        String projectRole = scanner.nextLine().trim();
        if (projectRole.isEmpty()) {
            projectRole = "Developer";
        }

        projectRepository.addMemberToProject(project.getId(), member.getId(), projectRole);
        System.out.println("[SUCCESS] " + member.getName() + " berhasil ditambahkan ke proyek sebagai " + projectRole);
    }

    private void handleAssignTask(Project project) {
        System.out.println("\n------------- BERIKAN TUGAS -------------");
        List<Member> members = project.getMembers();
        if (members.isEmpty()) {
            System.out.println("[ERROR] Tidak dapat memberikan tugas karena belum ada anggota di proyek.");
            return;
        }

        System.out.println("Pilih Anggota Tim Penerima Tugas:");
        for (int i = 0; i < members.size(); i++) {
            System.out.println((i + 1) + ". " + members.get(i).getName() + " (" + members.get(i).getRole() + ")");
        }
        System.out.print("Pilih nomor (1-" + members.size() + "): ");
        String numStr = scanner.nextLine().trim();
        int index;
        try {
            index = Integer.parseInt(numStr) - 1;
            if (index < 0 || index >= members.size()) {
                System.out.println("[ERROR] Pilihan di luar jangkauan.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input harus berupa angka.");
            return;
        }

        Member targetMember = members.get(index);

        System.out.print("Masukkan Judul Tugas: ");
        String title = scanner.nextLine().trim();
        System.out.print("Masukkan Deskripsi Tugas: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Masukkan Tenggat Waktu (YYYY-MM-DD): ");
        String deadlineStr = scanner.nextLine().trim();

        if (title.isEmpty() || deadlineStr.isEmpty()) {
            System.out.println("[ERROR] Judul dan Tenggat Waktu tidak boleh kosong.");
            return;
        }

        try {
            Date deadline = Date.valueOf(deadlineStr);
            Task task = new Task(project.getId(), targetMember.getId(), title, desc, deadline, "TODO");
            taskRepository.save(task);
            System.out.println("[SUCCESS] Tugas '" + title + "' berhasil ditugaskan kepada " + targetMember.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Format tanggal salah. Gunakan YYYY-MM-DD.");
        }
    }

    private void displayVisualProgress(Project project) {
        System.out.println("\n------------- LAPORAN PROGRES VISUAL -------------");
        List<Task> tasks = taskRepository.findByProjectId(project.getId());
        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas di proyek ini.");
            return;
        }

        int total = tasks.size();
        int todo = 0, inProgress = 0, done = 0;

        for (Task t : tasks) {
            switch (t.getStatus().toUpperCase()) {
                case "TODO":
                    todo++;
                    break;
                case "IN_PROGRESS":
                    inProgress++;
                    break;
                case "DONE":
                    done++;
                    break;
            }
        }

        double percentDone = ((double) done / total) * 100;
        int barLength = 20;
        int filledLength = (int) Math.round((percentDone / 100) * barLength);

        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < barLength; i++) {
            if (i < filledLength) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }

        System.out.println("Proyek   : " + project.getName());
        System.out.println("Progres  : [" + bar.toString() + "] " + String.format("%.2f", percentDone) + "%");
        System.out.println("Rincian  : ");
        System.out.println("  • TODO        : " + todo + " tugas");
        System.out.println("  • IN PROGRESS : " + inProgress + " tugas");
        System.out.println("  • DONE        : " + done + " tugas");
        System.out.println("  • Total       : " + total + " tugas");
    }

    private void handlePrintPDFReport(Project project) {
        System.out.println("\n------------- CETAK LAPORAN PDF -------------");
        System.out.println("Sedang membuat laporan PDF progres proyek...");
        String pdfPath = ReportService.generateProjectReport(project);
        if (pdfPath != null) {
            System.out.println("[SUCCESS] Laporan PDF berhasil dibuat!");
            System.out.println("Lokasi File: " + pdfPath);
        } else {
            System.out.println("[ERROR] Gagal membuat laporan PDF.");
        }
    }

    private boolean handleDeleteProject(Project project) {
        System.out.print("Apakah Anda yakin ingin menghapus proyek '" + project.getName() + "'? (y/N): ");
        String confirm = scanner.nextLine().trim();
        if ("y".equalsIgnoreCase(confirm)) {
            projectRepository.delete(project.getId());
            System.out.println("[SUCCESS] Proyek berhasil dihapus.");
            return true;
        }
        System.out.println("Penghapusan dibatalkan.");
        return false;
    }
}
