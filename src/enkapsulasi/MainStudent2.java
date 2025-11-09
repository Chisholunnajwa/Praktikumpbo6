/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class MainStudent2 {
       public static void main(String[] args) {
        Student2 s1 = new Student2("Sabila", 85);
        Student2 s2 = new Student2("Olyne", 92);
        Student s3 = new Student("Didy", 88);

        System.out.println("=== Data Awal ===");
        System.out.println(s1.getName() + " -> " + s1.getScore());
        System.out.println(s2.getName() + " -> " + s2.getScore());
        System.out.println(s3.getName() + " -> " + s3.getScore());

        // Ubah score lewat addScore dan reduceScore
        s1.addScore(5);
        s2.reduceScore(3);

        System.out.println("\n=== Setelah Diubah ===");
        System.out.println(s1.getName() + " -> " + s1.getScore());
        System.out.println(s2.getName() + " -> " + s2.getScore());
        System.out.println(s3.getName() + " -> " + s3.getScore());
}
}