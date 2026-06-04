import java.util.ArrayList;
import java.util.Collections;

public class Latihan2 {
    public static void main(String[] args) {
        ArrayList<String> daftarBuku = new ArrayList<>();

        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Perahu Kertas");

        ArrayList<String> bukuUnik = new ArrayList<>();
        for (String buku : daftarBuku) {
            if (!bukuUnik.contains(buku)) {
                bukuUnik.add(buku);
            }
        }

        Collections.sort(bukuUnik);

        System.out.println("Daftar Buku secara Urut:");
        for (int i = 0; i < bukuUnik.size(); i++) {
            System.out.println((i + 1) + ". " + bukuUnik.get(i));
        }

        String bukuDicari = "Mahaguru";
        if (bukuUnik.contains(bukuDicari)) {
            System.out.println("\nBuku " + bukuDicari + " ada");
        } else {
            System.out.println("\nBuku " + bukuDicari + " tidak ada");
        }

        bukuUnik.remove(bukuDicari);

        System.out.println("\nDaftar Buku setelah " + bukuDicari + " dipinjam:");
        int nomor = 1;
        for (String buku : bukuUnik) {
            System.out.println(nomor + ". " + buku);
            nomor++;
        }
    }
}
