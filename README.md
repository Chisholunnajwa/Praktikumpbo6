Deskripsi

Proyek ini berisi kumpulan program Java yang mendemonstrasikan konsep utama Pemrograman Berorientasi Objek (OOP) yaitu: 

Enkapsulasi

Immutability

Inheritance

Abstract Class & Polymorphism

program ini terdiri dari dua package utama:

1. enkapsulasi → fokus pada pengamanan data (private, getter/setter, validasi, immutability).

2. inheritance → fokus pada hubungan pewarisan dan abstraksi antar kelas.

Package: enkapsulasi

1. Student & MainStudent

    Menunjukkan enkapsulasi dasar dengan validasi nilai (0–100) dan penggunaan setter/getter. Menangani error dengan try-catch.

2. Student2 & MainStudent2

    Versi lebih aman tanpa setter langsung. Nilai hanya dapat diubah lewat addScore() dan reduceScore().

3. Team & MainTeam

    Mengelola daftar Student menggunakan ArrayList. Menampilkan anggota tim dan menjaga agar list asli tidak bisa dimodifikasi dari luar.

4. ImmutableStudent & MainImmutableStudent

    Menunjukkan objek yang tidak bisa diubah (immutable). Setiap kali nilai ingin diubah, dibuat objek baru, bukan memodifikasi yang lama.

Package: inheritance

1. Vehicle, Car, Motorcycle, VehicleTest

    Menunjukkan inheritance dan overriding. Setiap kendaraan memiliki perilaku start() berbeda.

2. Account, SavingsAccount, CheckingAccount, Bank

    Menampilkan data rekening dengan bunga dan limit overdraft.

3. Shape, Triangle, Rectangle, Circle, MainShape

    Kelas abstrak Shape dengan metode area(). Menunjukkan polimorfisme untuk menghitung total luas berbagai bentuk.
