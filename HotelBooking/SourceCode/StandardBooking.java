// Strategy 1: Kamar Standard
public class StandardBooking implements BookingStrategy {
    private static final double HARGA_PER_MALAM = 350000;

    @Override
    public double hitungHarga(int jumlahMalam, int jumlahTamu) {
        double total = HARGA_PER_MALAM * jumlahMalam;
        // Tambah biaya tamu ekstra jika lebih dari 2 orang
        if (jumlahTamu > 2) {
            total += (jumlahTamu - 2) * 50000 * jumlahMalam;
        }
        return total;
    }

    @Override
    public String getNamaStrategi() {
        return "Standard Room";
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Kamar standard dengan fasilitas dasar: AC, TV, WiFi, kamar mandi dalam.\n" +
               "  Harga dasar: Rp 350.000/malam | Kapasitas: 2 orang (ekstra: +Rp 50.000/orang/malam)";
    }
}
