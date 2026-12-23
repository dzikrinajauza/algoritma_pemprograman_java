# Algoritma & Pemrograman – Kalkulator Gaji Karyawan (Java)

Kumpulan tugas mata kuliah **Algoritma dan Pemrograman**, Program Studi Sistem Informasi, Universitas Terbuka (Semester 4) masa 20242.

Satu studi kasus dikerjakan bertahap: dari merancang logika, menulis program, sampai memakai array.

| Tahap | Isi | Konsep |
|---|---|---|
| [Tugas 1](tugas-1-algoritma) | Rangkuman, pseudocode, flowchart | Perancangan algoritma |
| [Tugas 2](tugas-2-percabangan-if) | `GajiKaryawan.java` | Input, operator, `if-else` |
| [Tugas 3](tugas-3-array) | `tugas3.java` | Array dan `if-else` |

## Studi kasus

Program menerima **golongan** dan **jam lembur**, lalu menghitung total penghasilan.

| Golongan | Gaji pokok |
|---|---|
| A | Rp5.000.000 |
| B | Rp6.500.000 |
| C | Rp9.500.000 |

| Jam lembur | 1 | 2 | 3 | 4 | 5 atau lebih |
|---|---|---|---|---|---|
| Persen dari gaji pokok | 30% | 32% | 34% | 36% | 38% |

**Total = gaji pokok + (gaji pokok × persen lembur)**

## Alur program

```mermaid
flowchart TD
    A([Mulai]) --> B[/Input golongan dan jam lembur/]
    B --> C{Golongan A, B, atau C?}
    C -- Tidak --> X[/Golongan tidak valid/] --> Z([Selesai])
    C -- Ya --> D[Tentukan gaji pokok]
    D --> E[Tentukan persen lembur]
    E --> F[Hitung gaji lembur dan total]
    F --> G[/Tampilkan hasil/]
    G --> Z
```

## Cara menjalankan

Butuh JDK (Java Development Kit).

```bash
cd tugas-2-percabangan-if
javac GajiKaryawan.java
java GajiKaryawan
```

Untuk Tugas 3:

```bash
cd tugas-3-array
javac tugas3.java
java tugas3
```

## Contoh hasil (Tugas 2)

```
Masukkan Golongan Karyawan (A/B/C): A
Masukkan Jumlah Jam Lembur: 5

===== RINCIAN PENGHASILAN =====
Golongan Karyawan : A
Gaji Pokok        : Rp. 5,000,000
Gaji Lembur       : Rp. 1,900,000
Total Penghasilan : Rp. 6,900,000
```

## Link YouTube Live Coding
[Live Coding Tugas 3](https://youtu.be/jI3uEVDDxrs?si=l87Za6e3pgBFtUz-)

## Yang saya pelajari

- Menerjemahkan soal menjadi flowchart dan pseudocode sebelum menulis kode
- Memakai `if-else` untuk aturan bertingkat
- Menyimpan data gaji dan persentase dalam array
- Menguji nilai batas, misalnya lembur lebih dari 5 jam

## Pengembangan berikutnya

- Validasi input jam lembur (angka negatif atau bukan angka)

## Penulis

**Dzikrina Jauza Hasna** – Sistem Informasi, Universitas Terbuka
