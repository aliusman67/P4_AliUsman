import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {

        //inisialisasi variable
        float makan, transport, belanja, total;

        //inisialisasi inputan
        Scanner inputan = new Scanner(System.in);

        //insialisasi user input
        System.err.print("Masukan Uang Makan: ");
        makan = inputan.nextFloat();
        
        System.out.print("Masukan Uang Transport: ");
        transport = inputan.nextFloat();

        System.out.print("Masukan Uang Belanja: ");
        belanja = inputan.nextFloat();

        //create logic code
        total = makan + transport + belanja;

        //create persentase
        float persen1 = (makan/total) * 100;
        float persen2 = (transport/total) * 100;
        float persen3 = (belanja/total) * 100;
        
        //create output program
        System.out.println("Total Pengeluaran Hari ini Rp." + total +"000");

        //create output persentase
        System.out.println("Persentase total pengeluaran makan adalah: " + makan +"%");
        System.out.println("Persentase total pengeluaran transport adalah: " + transport +"%");
        System.err.println("Persentase total pengeluaran belanja adalah: " + belanja +"%");
    }
    
}
