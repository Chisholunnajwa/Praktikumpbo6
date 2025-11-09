/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
import java.util.List;
public class MainTeam {
    public static void main(String[] args) {
        // Buat beberapa objek Student
        Student s1 = new Student("Sabila", 92);
        Student s2 = new Student("Olyne", 97);
        Student s3 = new Student("Didy", 88);

        // Buat tim dan tambahkan anggota
        Team team = new Team();
        team.addMember(s1);
        team.addMember(s2);
        team.addMember(s3);

        // Tampilkan anggota tim
        team.showTeam();

        // Ambil salinan list anggota
        List<Student> copiedList = team.getMembers();

        // Coba ubah salinan (tidak memengaruhi list asli di dalam Team)
        copiedList.clear();

        System.out.println("\nSetelah list salinan dihapus, daftar tim asli tetap:");
        team.showTeam();
    }
}