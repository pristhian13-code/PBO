package pbo_java;
import java.util.Scanner;

public class kuis2 {
    private int nim;
    private String nama;
    private double nilaitugas;
    private double nilaiuts;
    private double nilaiuas;

    kuis2 (int nim, String nama, double nilaitugas, double nilaiuts, double nilaiuas) {
        this.nim = nim;
        this.nama = nama;
        this.nilaitugas = nilaitugas;
        this.nilaiuts = nilaiuts;
        this.nilaiuas = nilaiuas;
    }

    public int getnim() { return nim; }
    public String getnama() { return nama; }

    public void setNilaitugas(double nilaitugas) {
        if (nilaitugas > 0 || nilaitugas < 100) {
            this.nilaitugas = nilaitugas;;   
        }
    }

    public void setNilaiuts(double nilaiuts) {
        if (nilaiuts > 0 || nilaiuts < 100) {
            this.nilaiuts = nilaiuts;   
        }
    }

    public void setNilaiuas(double nilaiuas) {
        if (nilaiuas > 0 || nilaiuas < 100) {
            this.nilaiuas = nilaiuas;   
        }    
    }

    public double nilaiakhir(){
        double nilaiakhir = (nilaitugas * 0.3) + (nilaiuts * 0.3) + (nilaiuas * 0.4);
        return nilaiakhir;

    }

    public String statuslulus(){
        if (nilaiakhir() >= 60) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    void tampilkaninfo(){
        System.out.println("\n==========================");
        System.out.println("Nama              :" + nama);
        System.out.println("Nim               :" + nim);
        System.out.printf("Nilai tugas       :%.0f%n", nilaitugas);
        System.out.printf("Nilai UTS         :%.0f%n", nilaiuts);
        System.out.printf("Nilai UAS         :%.0f%n\n", nilaiuas);
        System.out.printf("Nilai Akhir       :%.1f%n", nilaiakhir());
        System.out.printf("Status Kelulusan  :%s%n", statuslulus());

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan Nama : ");
        String nama = input.next();
        System.out.print("Masukkan NIM : ");
        int nim = input.nextInt();
        System.out.print("Masukkan nilai Tugas : ");
        double nilaitugas = input.nextDouble();
        System.out.print("Masukkan nilai UTS : ");
        double nilaiuts = input.nextDouble();
        System.out.print("Masukkan nilai UAS : ");
        double nilaiuas = input.nextDouble();

        kuis2 mahasiswa1 = new kuis2(nim, nama, nilaitugas, nilaiuts, nilaiuas);
        mahasiswa1.tampilkaninfo();

    }

}
