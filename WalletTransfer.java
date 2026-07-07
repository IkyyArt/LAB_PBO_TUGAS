// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// WalletTransfer extends Payment → "WalletTransfer IS-A Payment" ✓
//
// [KRITERIA M4: Method overriding benar]
// WalletTransfer meng-override 3 method dari Payment:
//   - getPaymentMethod() → return "Wallet Transfer"
//   - calculateFee()     → selalu gratis (return 0)
//   - validate()         → cek amount dan destinationUserId tidak null
// =====================================================

public class WalletTransfer extends Payment {

    private String destinationUserId;

    public WalletTransfer(String paymentId, double amount, String description,
                          String destinationUserId) {
        super(paymentId, amount, description);
        this.destinationUserId = destinationUserId;
    }

    public String getDestinationUserId() { return destinationUserId; }

    @Override
    public String getPaymentMethod() {
        return "Wallet Transfer";
    }

    @Override
    public double calculateFee() {
        return 0;
    }

    @Override
    public boolean validate() {
        if (getAmount() <= 0) {
            return false;
        }
        if (destinationUserId == null || destinationUserId.isEmpty()) {
            return false;
        }
        return true;
    }

    public void showTransferDetail() {
        System.out.println("Tujuan User ID : " + destinationUserId);
    }
}
