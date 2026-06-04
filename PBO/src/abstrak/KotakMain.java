package abstrak;

public class KotakMain {
    public static void main(String[] args) {
        Kotak kotak = new Kotak(4, 5);

        System.out.println("=== Sebelum Resize ===");
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());

        kotak.resize(2);

        System.out.println("\n=== Setelah Resize 2x ===");
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());
    }
}
