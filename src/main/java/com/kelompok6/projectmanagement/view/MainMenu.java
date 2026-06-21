package com.kelompok6.projectmanagement.view;

import java.util.List;
import java.util.Scanner;

import com.kelompok6.projectmanagement.model.Member;
import com.kelompok6.projectmanagement.repository.MemberRepository;
import com.kelompok6.projectmanagement.repository.impl.MemberRepositoryImpl;

public class MainMenu {
    private final MemberRepository memberRepository = new MemberRepositoryImpl();
    private final Scanner scanner = new Scanner(System.in);

    public void show() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println("   SISTEM MANAJEMEN PROYEK KELOMPOK (KEL 6)   ");
            System.out.println("==============================================");
            System.out.println("1. Login Pengguna");
            System.out.println("2. Registrasi Anggota Baru");
            System.out.println("3. Tampilkan Semua Anggota");
            System.out.println("4. Keluar");
            System.out.print("Pilih opsi (1-4): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleLogin();
                    break;
                case "2":
                    handleRegistration();
                    break;
                case "3":
                    displayAllMembers();
                    break;
                case "4":
                    System.out.println("\nTerima kasih telah menggunakan aplikasi ini!");
                    return;
                default:
                    System.out.println("\n[ERROR] Opsi tidak valid. Silakan coba lagi.");
            }
        }
    }

    private void handleLogin() {
        System.out.println("\n----------------- LOGIN -----------------");
        System.out.print("Masukkan Username: ");
        String username = scanner.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("[ERROR] Username tidak boleh kosong.");
            return;
        }

        Member member = memberRepository.findByUsername(username);
        if (member == null) {
            System.out.println("[ERROR] Anggota dengan username '" + username + "' tidak ditemukan.");
            return;
        }

        System.out.println("\n[SUCCESS] Login berhasil! Selamat datang, " + member.getName() + " (" + member.getRole() + ")");

        if ("PROJECT_MANAGER".equalsIgnoreCase(member.getRole())) {
            ProjectManagerMenu pmMenu = new ProjectManagerMenu(member, scanner);
            pmMenu.show();
        } else {
            MemberMenu mMenu = new MemberMenu(member, scanner);
            mMenu.show();
        }
    }

    private void handleRegistration() {
        System.out.println("\n--------------- REGISTRASI ---------------");
        System.out.print("Masukkan Nama Lengkap: ");
        String name = scanner.nextLine().trim();
        System.out.print("Masukkan Username: ");
        String username = scanner.nextLine().trim();

        if (name.isEmpty() || username.isEmpty()) {
            System.out.println("[ERROR] Nama dan Username tidak boleh kosong.");
            return;
        }

        // Check if username already exists
        if (memberRepository.findByUsername(username) != null) {
            System.out.println("[ERROR] Username '" + username + "' sudah digunakan.");
            return;
        }

        System.out.println("Pilih Peran:");
        System.out.println("1. PROJECT_MANAGER");
        System.out.println("2. MEMBER");
        System.out.print("Pilih (1-2): ");
        String roleChoice = scanner.nextLine().trim();
        String role;
        if ("1".equals(roleChoice)) {
            role = "PROJECT_MANAGER";
        } else if ("2".equals(roleChoice)) {
            role = "MEMBER";
        } else {
            System.out.println("[ERROR] Pilihan tidak valid. Registrasi dibatalkan.");
            return;
        }

        Member newMember = new Member(name, username, role);
        memberRepository.save(newMember);

        System.out.println("[SUCCESS] Anggota berhasil didaftarkan dengan ID: " + newMember.getId());
    }

    private void displayAllMembers() {
        System.out.println("\n------------- DAFTAR ANGGOTA -------------");
        List<Member> members = memberRepository.findAll();
        if (members.isEmpty()) {
            System.out.println("Belum ada anggota yang terdaftar.");
            return;
        }

        System.out.printf("%-5s | %-20s | %-15s | %-15s\n", "ID", "Nama", "Username", "Role");
        System.out.println("-----------------------------------------------------------------");
        for (Member m : members) {
            System.out.printf("%-5d | %-20s | %-15s | %-15s\n", m.getId(), m.getName(), m.getUsername(), m.getRole());
        }
    }
}
