import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== JAWARA PAY - MILESTONE 4 =====");
        System.out.println();

        Scanner sc = new Scanner(System.in);

        System.out.println("Pilih jenis akun:");
        System.out.println("1. Regular User  (limit Rp 2 juta, cashback 1%)");
        System.out.println("2. Premium User  (limit Rp 10 juta, cashback 5%)");
        System.out.println("3. Merchant User (limit Rp 50 juta, bisa terima pembayaran)");
        System.out.print("Pilihan kamu (1/2/3): ");
        int pilihan = sc.nextInt();
        sc.nextLine();

        User user;

        if (pilihan == 1) {
            user = new RegularUser("USR001", "Budi Santoso", "08123456789");
        } else if (pilihan == 2) {
            user = new PremiumUser("USR002", "Ani Wijaya", "08987654321");
        } else if (pilihan == 3) {
            user = new MerchantUser("USR003", "Pak Joko", "08111222333", "Toko Joko");
        } else {
            System.out.println("Pilihan tidak valid, otomatis masuk sebagai Regular User.");
            user = new RegularUser("USR001", "Budi Santoso", "08123456789");
        }

        System.out.println();
        System.out.println("Login berhasil!");
        System.out.println();
        user.showBalance();

        System.out.println("Tipe akun         : " + user.getAccountType());
        System.out.printf( "Transaction Limit : Rp %,.0f%n", user.getTransactionLimit());
        System.out.printf( "Cashback Rate     : %.0f%%%n", user.getCashbackRate() * 100);
        System.out.println();

        if (user instanceof RegularUser) {
            ((RegularUser) user).showAccountInfo();
        } else if (user instanceof PremiumUser) {
            ((PremiumUser) user).showAccountInfo();
        } else if (user instanceof MerchantUser) {
            ((MerchantUser) user).showAccountInfo();
        }
        //User user2 = new User("USR999", "Test", "000"); 
        System.out.println("\n=== TOP UP ===");
        user.topUp(1000000);

        System.out.println("\n=== DEMO POLYMORPHISM: processPayment ===");

        Payment p1 = new BankTransfer("PAY001", 200000, "Bayar tagihan listrik", "BCA", "1234567890");

        Payment p2 = new QRPayment("PAY002", 50000,  "Beli kopi",          "MRCH-KOPI-01");
        Payment p3 = new QRPayment("PAY003", 500000, "Belanja supermarket", "MRCH-SUPER-02");

        Payment p4 = new WalletTransfer("PAY004", 100000, "Bayar utang ke teman", "USR002");

        Payment[] semuaPayment = {p1, p2, p3, p4};

        for (int i = 0; i < semuaPayment.length; i++) {
            user.processPayment(semuaPayment[i]);
        }

        System.out.println("\n=== DEMO VALIDATE (aturan berbeda tiap subclass) ===");
        System.out.println("BankTransfer valid?   : " + p1.validate());
        System.out.println("QRPayment valid?      : " + p2.validate());
        System.out.println("WalletTransfer valid? : " + p4.validate());

        Payment paymentGagal = new BankTransfer("PAY999", 50000, "Test gagal", null, null);
        System.out.println("BankTransfer (bank null) valid? : " + paymentGagal.validate());

        System.out.println("\n=== DEMO CALCULATE FEE (tiap subclass berbeda) ===");
        System.out.printf("BankTransfer fee (Rp 200rb)        : Rp %,.0f%n", p1.calculateFee());
        System.out.printf("QRPayment fee (Rp 50rb < 100rb)    : Rp %,.0f%n", p2.calculateFee());
        System.out.printf("QRPayment fee (Rp 500rb x 0.7%%)   : Rp %,.0f%n", p3.calculateFee());
        System.out.printf("WalletTransfer fee (gratis)        : Rp %,.0f%n", p4.calculateFee());

        System.out.println("\n=== SALDO AKHIR ===");
        user.showBalance();

        user.showTransactionHistory();

        System.out.println("\n=== FITUR BONUS: PIN KEAMANAN ===");
        user.setPin("1234");

        Payment p5 = new QRPayment("PAY005", 20000, "Beli snack", "MRCH-SNACK-03");

        System.out.println("\n-- Coba bayar dengan PIN BENAR --");
        user.processPayment(p5, "1234");

        System.out.println("\n-- Coba bayar dengan PIN SALAH --");
        user.processPayment(p5, "0000");

        System.out.println("\n=== SALDO AKHIR SETELAH DEMO PIN ===");
        user.showBalance();

        sc.close();
    }
}
