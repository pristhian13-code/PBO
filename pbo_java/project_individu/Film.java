package pbo_java.project_individu;

public class Film {
    // atribut private (information hiding)
    private String judul;
    private double harga;
    private int sisa;

    // variabel static: disimpan di static space (heap), dipakai bersama oleh semua objek Film
    private static int jumlahFilm = 0;

    // constructor: mengisi data awal saat objek dibuat
    public Film(String judul, double harga, int sisa) {
        this.judul = judul;
        this.harga = harga;
        this.sisa = sisa;
        jumlahFilm++; // setiap objek baru menambah penghitung bersama
    }

    // method static: dipanggil lewat nama class, Film.getJumlahFilm()
    public static int getJumlahFilm() { return jumlahFilm; }

    // getter: membaca nilai atribut
    public String getJudul() { return judul; }
    public double getHarga() { return harga; }
    public int getSisa() { return sisa; }

    // setter: mengubah sisa kursi, dengan validasi tidak boleh minus
    public void setSisa(int sisa) {
        if (sisa >= 0) this.sisa = sisa;
    }

    // menghitung total harga (harga hari x jumlah tiket)
    // boleh di-override oleh class anak
    public double getTotal(int hari, int jumlah) {
        return Tarif.hargahari(harga, hari) * jumlah;
    }
    
    // kategori film; di-override oleh class anak (Premium, IMAX)
    public String getKategori() {
        return "Film Reguler";
    }
}