import java.util.ArrayList;
import java.util.List;

public abstract class User {

    private String userId;
    private String name;
    private String phone;
    private double balance;
    private List<Transaction> transactionHistory;
    private String pin;

    public User(String userId, String name, String phone) {
        this.userId  = userId;
        this.name    = name;
        this.phone   = phone;
        this.balance = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public String getUserId()  { return userId; }
    public String getName()    { return name; }
    public String getPhone()   { return phone; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    public void setName(String name)   { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    public void topUp(double amount) {
        if (amount <= 0) {
            System.out.println("Top up gagal! Jumlah harus lebih dari 0.");
            return;
        }
        balance = balance + amount;
        Transaction trx = new Transaction(
            "TRX" + (transactionHistory.size() + 1),
            amount, "TOPUP", "SUCCESS"
        );
        transactionHistory.add(trx);
        System.out.printf("Top up berhasil! %s +Rp %,.0f%n", name, amount);
    }

    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Pembayaran gagal! Jumlah harus lebih dari 0.");
            return;
        }
        if (balance < amount) {
            System.out.println("Saldo tidak cukup!");
            System.out.printf("Saldo kamu: Rp %,.0f | Butuh: Rp %,.0f%n", balance, amount);
            Transaction trx = new Transaction(
                "TRX" + (transactionHistory.size() + 1),
                amount, "PAYMENT", "FAILED"
            );
            transactionHistory.add(trx);
            return;
        }
        balance = balance - amount;
        Transaction trx = new Transaction(
            "TRX" + (transactionHistory.size() + 1),
            amount, "PAYMENT", "SUCCESS"
        );
        transactionHistory.add(trx);
        System.out.printf("Pembayaran berhasil! %s -Rp %,.0f%n", name, amount);
    }

    public void processPayment(Payment p) {
        boolean isValid = p.validate();

        if (isValid == false) {
            System.out.println("Pembayaran tidak valid! Cek data pembayaranmu.");
            return;
        }

        double fee   = p.calculateFee();
        double total = p.getAmount() + fee;

        System.out.println("\n>> Memproses: " + p.getPaymentMethod());
        p.showPaymentInfo();

        pay(total);
    }

    public void showBalance() {
        System.out.println("------------------------------");
        System.out.println("ID    : " + userId);
        System.out.println("Nama  : " + name);
        System.out.println("Tipe  : " + getAccountType());
        System.out.printf( "Saldo : Rp %,.0f%n", balance);
        System.out.println("------------------------------");
    }

    public void showTransactionHistory() {
        System.out.println("\n=== RIWAYAT TRANSAKSI: " + name + " ===");
        if (transactionHistory.isEmpty()) {
            System.out.println("(Belum ada transaksi)");
        } else {
            for (int i = 0; i < transactionHistory.size(); i++) {
                System.out.println((i + 1) + ". " + transactionHistory.get(i));
            }
        }
        System.out.println("====================================\n");
    }

    // =====================================================
    // [FITUR BONUS: PIN / Password Keamanan]
    // PIN wajib 4 digit angka. Digunakan untuk mengamankan
    // transaksi pembayaran (pay & processPayment) supaya
    // tidak sembarang orang bisa transaksi pakai akun ini.
    // =====================================================

    public boolean hasPinSet() {
        return pin != null;
    }

    public void setPin(String newPin) {
        if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("PIN gagal disimpan! PIN harus 4 digit angka.");
            return;
        }
        this.pin = newPin;
        System.out.println("PIN berhasil diatur untuk akun " + name + ".");
    }

    public boolean verifyPin(String inputPin) {
        if (!hasPinSet()) {
            System.out.println("Akun belum mengatur PIN. Silakan atur PIN terlebih dahulu.");
            return false;
        }
        return pin.equals(inputPin);
    }

    public void pay(double amount, String inputPin) {
        if (!verifyPin(inputPin)) {
            System.out.println("Transaksi dibatalkan! PIN salah.");
            return;
        }
        pay(amount);
    }

    public void processPayment(Payment p, String inputPin) {
        if (!verifyPin(inputPin)) {
            System.out.println("Transaksi dibatalkan! PIN salah.");
            return;
        }
        processPayment(p);
    }

    public abstract String getAccountType();

    public abstract double getTransactionLimit();

    public abstract double getCashbackRate();
}
