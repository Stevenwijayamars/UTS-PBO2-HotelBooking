// Interface Strategy Pattern untuk proses booking
public interface BookingStrategy {
    double hitungHarga(int jumlahMalam, int jumlahTamu);
    String getNamaStrategi();
    String getDeskripsiLayanan();
}
