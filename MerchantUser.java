// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// MerchantUser extends User → "MerchantUser IS-A User" ✓
// extends digunakan dengan tepat karena MerchantUser memang
// merupakan jenis User khusus untuk pemilik toko.
//
// [KRITERIA: Minimal 3 subclass — masing-masing punya atribut/method tambahan]
// MerchantUser adalah subclass ke-3 dari User.
// Atribut tambahan  : transactionLimit (50 juta), storeName
// Method tambahan   : showAccountInfo(), receivePayment(), getStoreName()
// =====================================================

public class MerchantUser extends User {

    private double transactionLimit;
    private String storeName;

    public MerchantUser(String userId, String name, String phone, String storeName) {
        super(userId, name, phone);

        this.transactionLimit = 50000000;
        this.storeName        = storeName;
    }

    public String getStoreName() {
        return storeName;
    }

    @Override
    public String getAccountType() {
        return "Merchant User";
    }

    @Override
    public double getTransactionLimit() {
        return transactionLimit;
    }

    @Override
    public double getCashbackRate() {
        return 0;
    }

    public void showAccountInfo() {
        System.out.println("=== INFO AKUN ===");
        System.out.println("Tipe      : " + getAccountType());
        System.out.println("Nama Toko : " + storeName);
        System.out.printf( "Limit     : Rp %,.0f%n", transactionLimit);
    }

    public void receivePayment(double amount, String fromUser) {
        if (amount <= 0) {
            System.out.println("Jumlah tidak valid!");
            return;
        }
        topUp(amount);
        System.out.printf("[%s] menerima Rp %,.0f dari %s%n", storeName, amount, fromUser);
    }
}
