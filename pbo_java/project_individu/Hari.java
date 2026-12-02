package pbo_java.project_individu;

public class Hari {
    // mengubah kode hari (0-6) menjadi nama hari
    public static String namahari(int kode) {
        String[] h = {"Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        return h[kode];
    }
}