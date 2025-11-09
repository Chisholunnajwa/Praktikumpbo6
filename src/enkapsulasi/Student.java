/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class Student {
    private String name;
    private int score;

    // Constructor
    public Student(String name, int score) {
        this.name = name;
        setScore(score); // gunakan setter agar validasi tetap jalan
    }

    // Getter untuk name
    public String getName() {
        return name;
    }

    // Getter untuk score
    public int getScore() {
        return score;
    }

    // Setter untuk score dengan validasi 0–100
    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 sampai 100");
        }
        this.score = score;
    }

    // Method tambahan untuk menampilkan data student
    public void displayInfo() {
        System.out.println("Nama: " + name + " | Nilai: " + score);
    }

    void addScore(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void reduceScore(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}