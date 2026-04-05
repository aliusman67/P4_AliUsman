import java.util.Scanner;

public class latihan3 {
    public static void main(String[] args) {
        float makan, transport, belanja, total, diskon;

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Uang makan: ");
        makan = input.nextFloat();

        System.out.print("Masukan Uang transport: ");
        transport = input.nextFloat();

        System.out.print("Masukan Uang belanja: ");
        belanja = input.nextFloat();

        //logic app
        total = makan + transport + belanja;
        diskon = total * 10/100;

        float NetHarga = total - diskon;

        System.out.println("Total Pengeluaran Sebelum Diskon Adalah, Rp." + total);
        System.out.println("Total Diskon yang didapatkan, Rp."  +diskon);
        System.out.print("Total Pembayaran Setelah Diskon, Rp." + NetHarga);



    }
    
}
