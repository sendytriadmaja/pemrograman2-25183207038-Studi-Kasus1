# pemrograman2-25183207038-Studi-Kasus1


- Nama: Sendy Tri Admaja
- NIM: 25183207038
- Kelas: PTI 3A

Cara Menjalankan
javac *.java
java Main


Screenshot output
<img width="959" height="538" alt="Screenshot 2026-12-19 191425" src="https://github.com/user-attachments/assets/4ce3a004-a430-4179-9167-0dd9416279a3" />

Jawaban Pertanyaan Analisis

1. Mengapa class Kendaraan dibuat abstract? Apa yang terjadi jika menulis `new Kendaraan(...)`?**

Karena Kendaraan hanya konsep umum dan cara menghitung biayanya berbeda untuk tiap jenis. Dengan abstract, setiap subclass konkret wajib membuat `hitungBiayaSewa()`. Jika menulis `new Kendaraan(...)`, program gagal dikompilasi (error: Kendaraan is abstract; cannot be instantiated).

2. Apa keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan?**

Semua kendaraan bisa diproses dengan satu perulangan. Java otomatis memanggil `hitungBiayaSewa()` sesuai objek aslinya (polymorphism). Jika ada jenis kendaraan baru, logika perulangan tidak perlu diubah.
