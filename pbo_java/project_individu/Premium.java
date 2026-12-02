package pbo_java.project_individu;

// SUB CLASS 2 dari Film: kursi premium, ada biaya tambahan per tiket
public class Premium extends Film {
    private double biayaTambahan;

    public Premium(String judul, double harga, int sisa, double biayaTambahan) {
        super(judul, harga, sisa) ;
        this.biayaTambahan = biayaTambahan;
    }

    public double getBiayaTambahan() { return biayaTambahan; }

    @Override
    public double getTotal(int hari, int jumlah) {
        return super.getTotal(hari, jumlah) + (biayaTambahan * jumlah);
    }

    @Override
    public String getKategori() {
        return "Film Premium";
    }
}