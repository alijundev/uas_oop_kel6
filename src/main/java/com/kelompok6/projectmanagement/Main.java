package com.kelompok6.projectmanagement;

import java.sql.Connection;

import com.kelompok6.projectmanagement.config.DatabaseConfig;
import com.kelompok6.projectmanagement.view.MainMenu;

public class Main {
    public static void main(String[] args) {
        System.out.println("Memulai aplikasi...");
        try {
            // Test connection
            Connection conn = DatabaseConfig.getConnection();
            conn.close();
            System.out.println("[INFO] Koneksi database sukses!");
        } catch (Exception e) {
            System.out.println("[WARNING] Koneksi database gagal! Periksa status Docker MySQL Anda.");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Pastikan container mysql berjalan di port 3307.");
            return;
        }

        // Jalankan Menu Utama
        MainMenu mainMenu = new MainMenu();
        mainMenu.show();
    }
}