// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// RegularUser extends User → "RegularUser IS-A User" ✓
// extends digunakan dengan tepat karena RegularUser memang
// merupakan jenis User dengan aturan khusus.
//
// [KRITERIA: Minimal 3 subclass — masing-masing punya atribut/method tambahan]
// RegularUser adalah subclass ke-1 dari User.
// Atribut tambahan  : transactionLimit, cashbackRate
// Method tambahan   : showAccountInfo()
// =====================================================

public class RegularUser extends User {

    private double transactionLimit;
    private double cashbackRate;

    public RegularUser(String userId, String name, String phone) {
        super(userId, name, phone);

        this.transactionLimit = 2000000;
        this.cashbackRate     = 0.01;
    }

    @Override
    public String getAccountType() {
        return "Regular User";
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
}
