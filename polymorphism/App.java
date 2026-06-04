package polymorphism;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Panjang: ");
        double panjang = sc.nextDouble();
        System.out.print("Masukkan Lebar: ");
        double lebar = sc.nextDouble();

        BangunDatar pp = new PersegiPanjang(panjang, lebar);
        System.out.println("Luas Persegi panjang adalah " + pp.hitungLuas());

        System.out.print("Masukkan Panjang: ");
        double alas = sc.nextDouble();
        System.out.print("Masukkan Tinggi: ");
        double tinggi = sc.nextDouble();

        BangunDatar seg = new Segitiga(alas, tinggi);
        System.out.println("Luas Segitiga siku-siku adalah " + seg.hitungLuas());

        System.out.print("Masukkan Jari-jari Lingkaran: ");
        double r = sc.nextDouble();

        BangunDatar lingkaran = new Lingkaran(r);
        System.out.printf("Luas Lingkaran adalah %.2f%n", lingkaran.hitungLuas());

        sc.close();
    }
}
