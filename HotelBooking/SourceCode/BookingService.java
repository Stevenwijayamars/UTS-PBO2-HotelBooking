import java.util.ArrayList;
import java.util.List;

// SRP: class ini hanya bertanggung jawab mengelola logika bisnis booking
public class BookingService {
    private List<Booking> daftarBooking = new ArrayList<>();
    private int counterBooking = 1;

    public Booking buatBooking(String namaTamu, String jenisKamar,
                                int jumlahMalam, int jumlahTamu) {
        // Gunakan Factory untuk buat strategy - object tidak dibuat langsung
        BookingStrategy strategy = BookingFactory.create(jenisKamar);
        double totalHarga = strategy.hitungHarga(jumlahMalam, jumlahTamu);

        String idBooking = String.format("BKG-%03d", counterBooking++);
        Booking booking = new Booking(idBooking, namaTamu,
            strategy.getNamaStrategi(), jumlahMalam, jumlahTamu, totalHarga);

        daftarBooking.add(booking);
        return booking;
    }

    public List<Booking> getDaftarBooking() {
        return daftarBooking;
    }

    public void tampilkanInfoKamar(String jenisKamar) {
        BookingStrategy strategy = BookingFactory.create(jenisKamar);
        System.out.println("\n  [INFO] " + strategy.getNamaStrategi());
        System.out.println("  " + strategy.getDeskripsiLayanan());
    }
}
