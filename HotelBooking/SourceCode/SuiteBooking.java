// Strategy 3: Suite Room
public class SuiteBooking implements BookingStrategy {
    private static final double HARGA_PER_MALAM = 1500000;

    @Override
    public double hitungHarga(int jumlahMalam, int jumlahTamu) {
        double total = HARGA_PER_MALAM * jumlahMalam;
        // Diskon bertingkat: >3 malam = 15%, >7 malam = 25%
        if (jumlahMalam > 7) {
            total *= 0.75;
        } else if (jumlahMalam > 3) {
            total *= 0.85;
        }
        // Biaya tamu ekstra jika lebih dari 4 orang
        if (jumlahTamu > 4) {
            total += (jumlahTamu - 4) * 100000 * jumlahMalam;
        }
        return total;
    }

    @Override
    public String getNamaStrategi() {
        return "Suite Room";
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Suite mewah dengan fasilitas bintang 5: ruang tamu, jacuzzi, minibar premium, butler service.\n" +
               "  Harga dasar: Rp 1.500.000/malam | Diskon 15% (>3 malam) / 25% (>7 malam) | Kapasitas: 4 orang";
    }
}
