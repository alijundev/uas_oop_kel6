package com.kelompok6.projectmanagement;

import java.io.File;
import java.sql.Date;
import java.util.List;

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

public class RepositoryReportTest {
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("    MEMULAI PENGUJIAN INTEGRASI DATABASE & PDF  ");
        System.out.println("================================================");

        MemberRepository memberRepo = new MemberRepositoryImpl();
        ProjectRepository projectRepo = new ProjectRepositoryImpl();
        TaskRepository taskRepo = new TaskRepositoryImpl();

        // 1. Uji Registrasi / Simpan Member
        System.out.println("[TEST] 1. Menguji penyimpanan Member...");
        String testUsername = "tester_" + System.currentTimeMillis();
        Member testMember = new Member("Test User", testUsername, "MEMBER");
        memberRepo.save(testMember);
        
        if (testMember.getId() > 0) {
            System.out.println("  -> [OK] Member berhasil disimpan dengan ID: " + testMember.getId());
        } else {
            System.out.println("  -> [ERROR] Gagal menyimpan Member.");
            System.exit(1);
        }

        // 2. Uji Cari Member
        System.out.println("[TEST] 2. Menguji pencarian Member...");
        Member retrievedMember = memberRepo.findByUsername(testUsername);
        if (retrievedMember != null && retrievedMember.getName().equals("Test User")) {
            System.out.println("  -> [OK] Member ditemukan berdasarkan username: " + retrievedMember);
        } else {
            System.out.println("  -> [ERROR] Gagal mencari Member.");
            System.exit(1);
        }

        // 3. Uji Buat Project
        System.out.println("[TEST] 3. Menguji pembuatan Project...");
        Project testProject = new Project("Proyek Uji Sistem", "Deskripsi untuk proyek pengujian otomatis.");
        projectRepo.save(testProject);
        if (testProject.getId() > 0) {
            System.out.println("  -> [OK] Project berhasil disimpan dengan ID: " + testProject.getId());
        } else {
            System.out.println("  -> [ERROR] Gagal menyimpan Project.");
            System.exit(1);
        }

        // 4. Uji Asosiasi Member ke Project
        System.out.println("[TEST] 4. Menguji penambahan Member ke Project...");
        projectRepo.addMemberToProject(testProject.getId(), testMember.getId(), "Tester Otomatis");
        List<Member> projectMembers = projectRepo.getProjectMembers(testProject.getId());
        boolean memberFoundInProject = false;
        for (Member m : projectMembers) {
            if (m.getId() == testMember.getId()) {
                memberFoundInProject = true;
                break;
            }
        }
        if (memberFoundInProject) {
            System.out.println("  -> [OK] Member berhasil diasosiasikan ke Project.");
        } else {
            System.out.println("  -> [ERROR] Gagal menambahkan Member ke Project.");
            System.exit(1);
        }

        // 5. Uji Buat Task
        System.out.println("[TEST] 5. Menguji pembuatan Task...");
        Date deadline = Date.valueOf("2026-12-31");
        Task testTask = new Task(testProject.getId(), testMember.getId(), "Menulis unit test", "Deskripsi task uji", deadline, "TODO");
        taskRepo.save(testTask);
        if (testTask.getId() > 0) {
            System.out.println("  -> [OK] Task berhasil dibuat dengan ID: " + testTask.getId());
        } else {
            System.out.println("  -> [ERROR] Gagal membuat Task.");
            System.exit(1);
        }

        // 6. Uji Cetak Laporan PDF (JasperReports)
        System.out.println("[TEST] 6. Menguji pembuatan laporan PDF...");
        String pdfPath = ReportService.generateProjectReport(testProject);
        if (pdfPath != null) {
            File pdfFile = new File(pdfPath);
            if (pdfFile.exists() && pdfFile.length() > 0) {
                System.out.println("  -> [OK] Laporan PDF berhasil dibuat di: " + pdfPath + " (" + pdfFile.length() + " bytes)");
            } else {
                System.out.println("  -> [ERROR] Laporan PDF dibuat namun berkas kosong atau tidak ditemukan.");
                System.exit(1);
            }
        } else {
            System.out.println("  -> [ERROR] Gagal menghasilkan Laporan PDF.");
            System.exit(1);
        }

        // Cleanup
        System.out.println("[TEST] 7. Membersihkan data uji...");
        taskRepo.delete(testTask.getId());
        projectRepo.delete(testProject.getId());
        memberRepo.delete(testMember.getId());
        System.out.println("  -> [OK] Pembersihan selesai.");

        System.out.println("\n================================================");
        System.out.println("      PENGUJIAN SELESAI & SEMUA PENGUJIAN OK!   ");
        System.out.println("================================================");
    }
}
