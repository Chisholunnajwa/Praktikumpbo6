/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enkapsulasi;

/**
 *
 * @author Chisholunnajwa
 */
public class MainStudent {
    public static void main(String[] args) {
        // Objek dengan nilai valid
        Student s1 = new Student("Sabila", 92);
        s1.displayInfo();

        // Uji coba setter dengan nilai valid
        s1.setScore(85);
        System.out.println("Nilai baru Sabila: " + s1.getScore());

        // Objek dengan nilai tidak valid (akan lempar exception)
        try {
            Student s2 = new Student("Olyne", 120); // melebihi batas
            s2.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }
    }
}