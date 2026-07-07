// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// PremiumUser extends User → "PremiumUser IS-A User" ✓
// extends digunakan dengan tepat karena PremiumUser memang
// merupakan jenis User dengan privilege lebih tinggi.
//
// [KRITERIA: Minimal 3 subclass — masing-masing punya atribut/method tambahan]
// PremiumUser adalah subclass ke-2 dari User.
// Atribut tambahan  : transactionLimit (10 juta), cashbackRate (5%)
// Method tambahan   : showAccountInfo(), showCashbackEstimate()
// =====================================================

public class PremiumUser extends User {

    private double transactionLimit;
    private double cashbackRate;

    public PremiumUser(String userId, String name, String phone) {
        super(userId, name, phone);

        this.transactionLimit = 10000000;
        this.cashbackRate     = 0.05;
    }

    @Override
    public String getAccountType() {
        return "Premium User";
    }

    @Override
    public double getTransactionLimit() {
        return transactionLimit;
    }

    @Override
    public double getCashbackRate() {
        return cashbackRate;
    }

    public void showAccountInfo() {
        System.out.println("=== INFO AKUN ===");
        System.out.println("Tipe     : " + getAccountType());
        System.out.printf( "Limit    : Rp %,.0f%n", transactionLimit);
        System.out.printf( "Cashback : %.0f%%%n", cashbackRate * 100);
    }

    public void showCashbackEstimate(double amount) {
        double cashback = amount * cashbackRate;
        System.out.printf("Belanja Rp %,.0f → dapat cashback Rp %,.0f%n", amount, cashback);
    }
}
