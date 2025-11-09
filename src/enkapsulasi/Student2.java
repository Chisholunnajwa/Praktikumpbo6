/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class Student2 {
    private String name;
    private int score;

    // Constructor
    public Student2(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai awal harus antara 0 sampai 100");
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

    // Method untuk menambah nilai
    public void addScore(int delta) {
        if (score + delta > 100) {
            score = 100; // batasi maksimal 100
        } else {
            score += delta;
        }
    }

    // Method untuk mengurangi nilai
    public void reduceScore(int delta) {
        if (score - delta < 0) {
            score = 0; // batasi minimal 0
        } else {
            score -= delta;
        }
    }

    public void displayInfo() {
        System.out.println("Nama: " + name + " | Nilai: " + score);
    }
}
// penjelasan
    // pendekatan ini lebih bagus karena:
    // 1. pengelolaan nilai lebih aman dan terkontrol Pendekatan ini lebih aman karena nilai score tidak bisa diubah sembarangan dari luar.
    // 2. Validasi selalu dijalankan, mencegah nilai invalid.
    // 3. Tanpa setter langsung, kita bisa mengontrol setiap perubahan melalui logika di dalam metode addScore() dan reduceScore().