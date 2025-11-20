package com.mycompany.perpustakaan;

import java.util.Scanner;

public class Perpustakaan  {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Daftar buku (array)
        String[] buku = {
                "Buku Matematika",
                "Buku IPA",
                "Buku PPKN",
                "Buku Sejarah",
                "Buku Bahasa Inggris"
        };

        int menu = 0;

        while (menu != 4) {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            if (menu == 1) {
                System.out.println("\n-- DAFTAR BUKU --");
                for (int i = 0; i < buku.length; i++) {
                    System.out.println((i + 1) + ". " + buku[i]);
                }
            }

            else if (menu == 2) {
                System.out.println("\n-- PINJAM BUKU --");
                for (int i = 0; i < buku.length; i++) {
                    System.out.println((i + 1) + ". " + buku[i]);
                }
                System.out.print("Pilih nomor buku: ");
                int pilih = input.nextInt();
                System.out.println("Buku berhasil dipinjam!");
            }

            else if (menu == 3) {
                System.out.println("\n-- KEMBALIKAN BUKU --");
                System.out.println("Buku berhasil dikembalikan!");
            }

            else if (menu == 4) {
                System.out.println("Keluar dari program...");
            }

            else {
                System.out.println("Menu tidak ada!");
            }
        }

        input.close();
    }
}