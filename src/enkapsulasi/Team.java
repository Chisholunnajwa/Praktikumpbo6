/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
import java.util.ArrayList;
import java.util.List;

public class Team {
    // Daftar anggota tim, bersifat private agar tidak bisa diakses langsung
    private List<Student> members = new ArrayList<>();

    // Menambahkan anggota baru ke tim
    public void addMember(Student s) {
        members.add(s);
    }

    // Mengembalikan salinan daftar anggota (bukan list asli)
    public List<Student> getMembers() {
        return new ArrayList<>(members);
    }

    // Menampilkan semua anggota tim
    public void showTeam() {
        System.out.println("Daftar Anggota Tim:");
        for (Student s : members) {
            System.out.println("- " + s.getName() + " (Nilai: " + s.getScore() + ")");
        }
    }
}