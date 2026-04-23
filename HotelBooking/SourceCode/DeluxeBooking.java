// Strategy 2: Kamar Deluxe
public class DeluxeBooking implements BookingStrategy {
    private static final double HARGA_PER_MALAM = 650000;

    @Override
    public double hitungHarga(int jumlahMalam, int jumlahTamu) {
        double total = HARGA_PER_MALAM * jumlahMalam;
        // Diskon 10% jika menginap lebih dari 3 malam
        if (jumlahMalam > 3) {
            total *= 0.90;
        }
        // Biaya tamu ekstra jika lebih dari 2 orang
        if (jumlahTamu > 2) {
            total += (jumlahTamu - 2) * 75000 * jumlahMalam;
        }
        return total;
    }

    @Override
    public String getNamaStrategi() {
        return "Deluxe Room";
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Kamar deluxe dengan fasilitas premium: AC, Smart TV, WiFi cepat, bathtub, minibar.\n" +
               "  Harga dasar: Rp 650.000/malam | Diskon 10% untuk >3 malam | Ekstra: +Rp 75.000/orang/malam";
    }
}
