// Model class - SRP: hanya bertanggung jawab menyimpan data booking
public class Booking {
    private String idBooking;
    private String namaTamu;
    private String jenisKamar;
    private int jumlahMalam;
    private int jumlahTamu;
    private double totalHarga;

    public Booking(String idBooking, String namaTamu, String jenisKamar,
                   int jumlahMalam, int jumlahTamu, double totalHarga) {
        this.idBooking   = idBooking;
        this.namaTamu    = namaTamu;
        this.jenisKamar  = jenisKamar;
        this.jumlahMalam = jumlahMalam;
        this.jumlahTamu  = jumlahTamu;
        this.totalHarga  = totalHarga;
    }

    // Getters
    public String getIdBooking()   { return idBooking; }
    public String getNamaTamu()    { return namaTamu; }
    public String getJenisKamar()  { return jenisKamar; }
    public int getJumlahMalam()    { return jumlahMalam; }
    public int getJumlahTamu()     { return jumlahTamu; }
    public double getTotalHarga()  { return totalHarga; }
}
