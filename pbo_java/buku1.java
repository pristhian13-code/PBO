package pbo_java;

public class buku1 {
    String judul;
    String penulis;
    int tahunterbit;

    buku1 (String judul, String penulis, int tahunterbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunterbit = tahunterbit;
    }

    void tampilkaninfo(){
        System.out.println("\n==========================");
        System.out.println("judul       :" + judul);
        System.out.println("penulis     :" + penulis);
        System.out.println("tahunterbit :" + tahunterbit);

    }
   
    public static void main(String[] args) {
        buku1 buku1 = new buku1 ("Algoritma" ,"juanda_syahputra", 2006);
                    buku1.tampilkaninfo();

        buku1 buku2 = new buku1 ("Sistem_informasi", "rendy_gilang", 2022);
                    buku2.tampilkaninfo();

    }


}
