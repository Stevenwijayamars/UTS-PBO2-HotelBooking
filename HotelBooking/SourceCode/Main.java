import java.util.List;
import java.util.Scanner;

// Main class - hanya sebagai entry point dan UI handler
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        System.out.println("=".repeat(55));
        System.out.println("   SELAMAT DATANG DI GRAND NUSANTARA HOTEL");
        System.out.println("      Sistem Booking Kamar Hotel v1.0");
        System.out.println("=".repeat(55));

        boolean running = true;
        while (running) {
            tampilkanMenu();
            System.out.print("\nPilih menu: ");
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    prosesBookingBaru();
                    break;
                case "2":
                    tampilkanInfoKamar();
                    break;
                case "3":
                    tampilkanRiwayatBooking();
                    break;
                case "4":
                    System.out.println("\n  Terima kasih sudah menggunakan sistem kami!");
                    System.out.println("  Sampai jumpa kembali di Grand Nusantara Hotel :)");
                    running = false;
                    break;
                default:
                    System.out.println("\n  [!] Pilihan tidak valid, coba lagi ya!");
            }
        }
        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n" + "-".repeat(55));
        System.out.println("  MENU UTAMA:");
        System.out.println("  1. Booking Kamar Baru");
        System.out.println("  2. Lihat Info & Harga Kamar");
        System.out.println("  3. Riwayat Booking");
        System.out.println("  4. Keluar");
        System.out.println("-".repeat(55));
    }

    private static void prosesBookingBaru() {
        System.out.println("\n  ===== FORM BOOKING KAMAR =====");

        System.out.print("  Nama lengkap tamu       : ");
        String nama = scanner.nextLine().trim();

        System.out.println("\n  Pilih jenis kamar:");
        BookingFactory.tampilkanDaftarKamar();
        System.out.print("  Masukkan jenis kamar    : ");
        String jenisKamar = scanner.nextLine().trim();

        // Validasi input jenis kamar
        try {
            bookingService.tampilkanInfoKamar(jenisKamar);
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
            return;
        }

        System.out.print("\n  Jumlah malam menginap   : ");
        int jumlahMalam;
        try {
            jumlahMalam = Integer.parseInt(scanner.nextLine().trim());
            if (jumlahMalam <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] Input jumlah malam tidak valid!");
            return;
        }

        System.out.print("  Jumlah tamu             : ");
        int jumlahTamu;
        try {
            jumlahTamu = Integer.parseInt(scanner.nextLine().trim());
            if (jumlahTamu <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] Input jumlah tamu tidak valid!");
            return;
        }

        try {
            Booking booking = bookingService.buatBooking(nama, jenisKamar, jumlahMalam, jumlahTamu);
            BookingPrinter.cetakStrukBooking(booking);
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
    }

    private static void tampilkanInfoKamar() {
        System.out.println("\n  ===== INFO & HARGA KAMAR =====");
        System.out.println("\n  Ketik nama kamar untuk melihat detail:");
        BookingFactory.tampilkanDaftarKamar();
        System.out.print("\n  Masukkan jenis kamar: ");
        String jenisKamar = scanner.nextLine().trim();
        try {
            bookingService.tampilkanInfoKamar(jenisKamar);
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
    }

    private static void tampilkanRiwayatBooking() {
        List<Booking> daftarBooking = bookingService.getDaftarBooking();
        System.out.println("\n  ===== RIWAYAT BOOKING =====");
        if (daftarBooking.isEmpty()) {
            System.out.println("  Belum ada booking yang tercatat.");
        } else {
            System.out.println("  Total booking: " + daftarBooking.size() + " transaksi\n");
            for (Booking b : daftarBooking) {
                BookingPrinter.cetakRingkasanBooking(b);
            }
        }
    }
}
