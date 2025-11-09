/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class ImmutableStudent {
    private final String name;
    private final int score;

    // Constructor
    public ImmutableStudent(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 sampai 100");
        }
        this.name = name;
        this.score = score;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    /**
     * Membuat objek baru dengan score yang ditambah/dikurangi sesuai delta.
     * Tidak mengubah objek asli.
     */
    public ImmutableStudent withAddedScore(int delta) {
        int newScore = score + delta;

        // Batasi nilai 0..100
        if (newScore > 100) newScore = 100;
        if (newScore < 0) newScore = 0;

        // Kembalikan objek baru (bukan ubah yang lama)
        return new ImmutableStudent(name, newScore);
    }

    // Menampilkan data
    public void displayInfo() {
        System.out.println("Nama: " + name + " | Nilai: " + score);
    }
}