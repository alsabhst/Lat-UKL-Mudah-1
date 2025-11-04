import java.util.Scanner;

public class BiayaPengiriman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan berat barang (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak pengiriman (km):");
        double jarak = input.nextDouble();

        System.out.print("Masukkan panjang paket (cm): "); 
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi paket (cm): ");
        double tinggi = input.nextDouble();

        double volume = panjang * lebar * tinggi;

        double biayaPerKg = (jarak <= 10) ? 4250 : 6000;
        double totalBiaya = berat * biayaPerKg;

        if (volume > 100) {
            totalBiaya += 50000;
        }

        System.out.println("Volume paket : " + volume + " cm3");
        System.out.println("Biaya per kg : Rp " + biayaPerKg);
        System.out.println("Total biaya pengiriman : Rp " + totalBiaya);

        input.close();
    }
}