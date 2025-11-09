/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class MainImmutableStudent {
    public static void main(String[] args) {
        // Membuat objek ImmutableStudent
        ImmutableStudent s1 = new ImmutableStudent("Sabila", 92);
        ImmutableStudent s2 = new ImmutableStudent("Olyne", 97);
        ImmutableStudent s3 = new ImmutableStudent("Didy", 88);

        // Menampilkan data awal
        System.out.println("=== Data Awal ===");
        System.out.println(s1.getName() + " - Nilai: " + s1.getScore());
        System.out.println(s2.getName() + " - Nilai: " + s2.getScore());
        System.out.println(s3.getName() + " - Nilai: " + s3.getScore());

        // Membuat objek baru dengan score bertambah
        ImmutableStudent s1Update = s1.withAddedScore(5);
        ImmutableStudent s2Update = s2.withAddedScore(2);
        ImmutableStudent s3Update = s3.withAddedScore(7);

        // Menampilkan data setelah update
        System.out.println("\n=== Data Setelah Update ===");
        System.out.println(s1Update.getName() + " - Nilai: " + s1Update.getScore());
        System.out.println(s2Update.getName() + " - Nilai: " + s2Update.getScore());
        System.out.println(s3Update.getName() + " - Nilai: " + s3Update.getScore());

        // Menampilkan data lama tetap tidak berubah
        System.out.println("\n=== Data Lama Tetap ===");
        System.out.println(s1.getName() + " - Nilai: " + s1.getScore());
        System.out.println(s2.getName() + " - Nilai: " + s2.getScore());
        System.out.println(s3.getName() + " - Nilai: " + s3.getScore());
    }
}