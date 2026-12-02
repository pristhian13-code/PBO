package pbo_java.project_individu;

public class Tarif {
    // Sabtu (6) dan Minggu (0) harga naik Rp 10.000
    public static double hargahari(double harga, int kode) {
        return (kode == 0 || kode == 6) ? harga + 10000 : harga;
    }

    // diskon 15% jika total > 250.000, 5% jika total > 150.000
    public static double diskon(double total) {
        if (total > 250000) return total * 0.15;
        else if (total > 150000) return total * 0.05;
        else return 0;
    }
}