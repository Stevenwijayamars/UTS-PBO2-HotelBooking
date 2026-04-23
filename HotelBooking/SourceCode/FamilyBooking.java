// Strategy 4: Family Room (menunjukkan OCP - mudah tambah jenis baru tanpa ubah class lama)
public class FamilyBooking implements BookingStrategy {
    private static final double HARGA_PER_MALAM = 900000;

    @Override
    public double hitungHarga(int jumlahMalam, int jumlahTamu) {
        double total = HARGA_PER_MALAM * jumlahMalam;
        // Family room sudah include 4 orang
        if (jumlahTamu > 4) {
            total += (jumlahTamu - 4) * 60000 * jumlahMalam;
        }
        // Promo weekend (anggap setiap booking dapat diskon 5% sebagai family package)
        total *= 0.95;
        return total;
    }

    @Override
    public String getNamaStrategi() {
        return "Family Room";
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Kamar keluarga luas dengan 2 kamar tidur, dapur kecil, ruang bermain anak.\n" +
               "  Harga dasar: Rp 900.000/malam | Family package diskon 5% | Kapasitas: 4 orang";
    }
}
