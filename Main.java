import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //inisialisasi variable
        float realisasi, kehadiran, tugas, uts, uas, total;
        float b_kehadiran, b_tugas, b_uts, b_uas;

        //input user
        System.out.print("Masukan Realisasi: ");
        realisasi = sc.nextFloat();

        System.out.print("Masukan Kehadiran: ");
        kehadiran = sc.nextFloat();

        System.out.print("Masukan Tugas: ");
        tugas = sc.nextFloat();

        System.out.print("Masukan UTS: ");
        uts = sc.nextFloat();

        System.out.print("Masukan UAS: ");
        uas = sc.nextFloat();

        //logika perhitungan nilai
        b_kehadiran = kehadiran / realisasi * 10;
        b_tugas = tugas * 20/100;
        b_uts = uts * 30/100;
        b_uas = uas * 40/100;

        total = b_kehadiran + b_tugas + b_uts + b_uas;

        //output nilai perhitungan
        System.out.println("Nilai Kehadira mahasiswa: " + b_kehadiran);
        System.err.println("Nilai tugas dari mahasiswa: " + b_tugas);
        System.err.println("Nilai UTS dari mahasiswa: " + b_uts);
        System.err.println("Nilai UAS dari mahasiswa: " + b_uas);
        System.err.println(" ");

        System.err.println("Rata-Rata nilai mahasiswa: " + total);
    }
}