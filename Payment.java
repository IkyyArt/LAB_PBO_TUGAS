// =====================================================
// CLASS Payment — PARENT CLASS untuk metode pembayaran
//
// Sama seperti User, Payment juga menjadi parent class.
// BankTransfer, QRPayment, WalletTransfer semuanya IS-A Payment.
// =====================================================

public abstract class Payment {

    private String paymentId;
    private double amount;
    private String description;

    public Payment(String paymentId, double amount, String description) {
        this.paymentId   = paymentId;
        this.amount      = amount;
        this.description = description;
    }

    public String getPaymentId()   { return paymentId; }
    public double getAmount()      { return amount; }
    public String getDescription() { return description; }

    public abstract String getPaymentMethod();

    public abstract double calculateFee();

    public abstract boolean validate();

    public void showPaymentInfo() {
        System.out.println("------------------------------");
        System.out.println("ID Bayar   : " + paymentId);
        System.out.println("Metode     : " + getPaymentMethod());
        System.out.printf( "Jumlah     : Rp %,.0f%n", amount);
        System.out.printf( "Biaya      : Rp %,.0f%n", calculateFee());
        System.out.printf( "Total      : Rp %,.0f%n", amount + calculateFee());
        System.out.println("Keterangan : " + description);
        System.out.println("------------------------------");
    }
}
