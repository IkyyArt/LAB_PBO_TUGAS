package abstrak;

public class BangunDatarMain {
    public static void main(String[] args) {
        Kotak kotak = new Kotak(5, 4);
        System.out.println("=== KOTAK ===");
        System.out.println("Jumlah Sisi : " + kotak.getJumlahSisi());
        System.out.println("Luas        : " + kotak.getLuas());
        System.out.println("Keliling    : " + kotak.getKeliling());

        System.out.println();

        Segitiga segitiga = new Segitiga(6, 8);
        System.out.println("=== SEGITIGA ===");
        System.out.println("Jumlah Sisi : " + segitiga.getJumlahSisi());
        System.out.println("Luas        : " + segitiga.getLuas());
        System.out.println("Keliling    : " + segitiga.getKeliling());
    }
}
