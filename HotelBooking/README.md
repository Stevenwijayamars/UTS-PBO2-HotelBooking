# 🏨 Sistem Booking Hotel - Grand Nusantara Hotel

**UTS Pemrograman Berorientasi Objek 2**

| Info | Detail |
|------|--------|
| Nama | Steven Wijaya |
| NIM | 24552011128 |
| Kelas | TIF RP 24 E |
| Tema | Sistem Booking Hotel |

---

## 📋 Deskripsi Sistem

Sistem Booking Hotel berbasis console yang mensimulasikan proses pemesanan kamar di **Grand Nusantara Hotel**. Program menerima input dari user, menentukan jenis proses berdasarkan input, dan menampilkan hasil berupa struk booking lengkap.

---

## 🏗️ Arsitektur & Design Pattern

### Structure OOP
Program dibagi menjadi beberapa class dengan tanggung jawab yang jelas:

| Class | Tipe | Tanggung Jawab |
|-------|------|----------------|
| `BookingStrategy` | Interface | Kontrak untuk semua strategy kalkulasi harga |
| `StandardBooking` | Strategy 1 | Hitung harga kamar Standard (Rp 350.000/malam) |
| `DeluxeBooking` | Strategy 2 | Hitung harga Deluxe + diskon >3 malam |
| `SuiteBooking` | Strategy 3 | Hitung harga Suite + diskon bertingkat |
| `FamilyBooking` | Strategy 4 | Hitung harga Family Room + paket 5% |
| `BookingFactory` | Factory Class | Buat object strategy berdasarkan input |
| `Booking` | Model Class | Simpan data satu transaksi booking |
| `BookingService` | Service Class | Logika bisnis & orchestration |
| `BookingPrinter` | Printer Class | Tampilkan output ke console |
| `Main` | Entry Point | Handle input user & alur menu |

### SOLID Principles
- **S (Single Responsibility):** Setiap class punya 1 tanggung jawab
- **O (Open/Closed):** `FamilyBooking` ditambah tanpa mengubah class lain

### Strategy Pattern
Interface `BookingStrategy` dengan 4 implementasi — tidak ada if-else panjang di proses utama.

### Factory Pattern
`BookingFactory.create(String jenis)` — object tidak dibuat langsung di `main`.

---

## 📁 Struktur Folder

```
HotelBooking/
└── src/
    ├── BookingStrategy.java   ← Interface (Strategy Pattern)
    ├── StandardBooking.java   ← Strategy 1
    ├── DeluxeBooking.java     ← Strategy 2
    ├── SuiteBooking.java      ← Strategy 3
    ├── FamilyBooking.java     ← Strategy 4 (bukti OCP)
    ├── BookingFactory.java    ← Factory Class
    ├── Booking.java           ← Model Class
    ├── BookingService.java    ← Service / Business Logic
    ├── BookingPrinter.java    ← Output Printer
    └── Main.java              ← Entry Point
```

---

## ▶️ Cara Menjalankan

```bash
# Masuk ke folder src
cd src

# Compile semua file Java
javac *.java

# Jalankan program
java Main
```

---

## 💰 Aturan Harga Kamar

| Jenis Kamar | Harga Dasar | Aturan Khusus |
|-------------|-------------|---------------|
| Standard Room | Rp 350.000/malam | Ekstra Rp 50.000/orang jika >2 tamu |
| Deluxe Room | Rp 650.000/malam | Diskon 10% jika >3 malam |
| Suite Room | Rp 1.500.000/malam | Diskon 15% (>3 malam) / 25% (>7 malam) |
| Family Room | Rp 900.000/malam | Family package diskon 5%, kapasitas 4 orang |
