/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Chisholunnajwa
 */
// class induk
class Account {
    String accNo;
    double balance;

    void showInfo() {
        System.out.println(accNo + " | Saldo: Rp " + (int) balance);
    }
}

class SavingsAccount extends Account {
    double interestRate; // misal 0.04 = 4%

    void addInterest() {
        balance += balance * interestRate;
    }

    void showInfo() {
        System.out.println(accNo + " | Tabungan | Saldo: Rp " + (int) balance +
                " | Bunga: " + (int) (interestRate * 100) + "%");
    }
}

class CheckingAccount extends Account {
    double overdraftLimit;

    void showInfo() {
        System.out.println(accNo + " | Giro      | Saldo: Rp " + (int) balance +
                " | Limit: Rp " + (int) overdraftLimit);
    }
}

public class Bank {
    public static void main(String[] args) {
        // Data rekening (berbeda dari contoh)
        SavingsAccount s1 = new SavingsAccount();
        s1.accNo = "SA010";
        s1.balance = 2500000;
        s1.interestRate = 0.04;
        s1.addInterest(); // tambahkan bunga

        CheckingAccount c1 = new CheckingAccount();
        c1.accNo = "CA015";
        c1.balance = 750000;
        c1.overdraftLimit = 1200000;

        SavingsAccount s2 = new SavingsAccount();
        s2.accNo = "SA022";
        s2.balance = 1800000;
        s2.interestRate = 0.02;
        s2.addInterest(); // tambahkan bunga

        // Simpan ke array
        Account[] accounts = {s1, c1, s2};

        // Output tampilan rapi
        System.out.println("================ Data Rekening Nasabah ================");
        for (Account acc : accounts) {
            acc.showInfo();
        }
        System.out.println("=======================================================");
    }
}