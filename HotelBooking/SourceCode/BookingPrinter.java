import java.text.NumberFormat;
import java.util.Locale;

// SRP: class ini hanya bertanggung jawab menampilkan/print output booking
public class BookingPrinter {

    private static final NumberFormat rupiahFormat =
        NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public static void cetakStrukBooking(Booking booking) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("         GRAND NUSANTARA HOTEL");
        System.out.println("       Jl. Raya Utama No.1, Jakarta");
        System.out.println("=".repeat(55));
        System.out.println("  BUKTI BOOKING KAMAR HOTEL");
        System.out.println("-".repeat(55));
        System.out.printf("  ID Booking    : %s%n", booking.getIdBooking());
        System.out.printf("  Nama Tamu     : %s%n", booking.getNamaTamu());
        System.out.printf("  Jenis Kamar   : %s%n", booking.getJenisKamar());
        System.out.printf("  Jumlah Malam  : %d malam%n", booking.getJumlahMalam());
        System.out.printf("  Jumlah Tamu   : %d orang%n", booking.getJumlahTamu());
        System.out.println("-".repeat(55));
        System.out.printf("  TOTAL BAYAR   : %s%n",
            rupiahFormat.format(booking.getTotalHarga()));
        System.out.println("=".repeat(55));
        System.out.println("  Terima kasih sudah memilih Grand Nusantara Hotel!");
        System.out.println("  Check-in: 14.00 WIB | Check-out: 12.00 WIB");
        System.out.println("=".repeat(55));
    }

    public static void cetakRingkasanBooking(Booking booking) {
        System.out.printf("  [%s] %s | %s | %d malam | %s%n",
            booking.getIdBooking(),
            booking.getNamaTamu(),
            booking.getJenisKamar(),
            booking.getJumlahMalam(),
            rupiahFormat.format(booking.getTotalHarga()));
    }
}
