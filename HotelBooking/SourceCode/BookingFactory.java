// Factory Class - object tidak dibuat langsung di main
public class BookingFactory {
    
    public static BookingStrategy create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "standard":
                return new StandardBooking();
            case "deluxe":
                return new DeluxeBooking();
            case "suite":
                return new SuiteBooking();
            case "family":
                return new FamilyBooking();
            default:
                throw new IllegalArgumentException("[ERROR] Jenis kamar '" + jenis + "' tidak tersedia!");
        }
    }

    public static void tampilkanDaftarKamar() {
        System.out.println("  1. standard  -> Standard Room");
        System.out.println("  2. deluxe    -> Deluxe Room");
        System.out.println("  3. suite     -> Suite Room");
        System.out.println("  4. family    -> Family Room");
    }
}
