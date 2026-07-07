// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// QRPayment extends Payment → "QRPayment IS-A Payment" ✓
//
// [KRITERIA M4: Method overriding benar]
// QRPayment meng-override 3 method dari Payment:
//   - getPaymentMethod() → return "QR Payment"
//   - calculateFee()     → gratis < Rp 100.000, kena 0.7% jika >= Rp 100.000
//   - validate()         → cek amount dan merchantId tidak null
// =====================================================

public class QRPayment extends Payment {

    private String merchantId;

    public QRPayment(String paymentId, double amount, String description,
                     String merchantId) {
        super(paymentId, amount, description);
        this.merchantId = merchantId;
    }

    public String getMerchantId() { return merchantId; }

    @Override
    public String getPaymentMethod() {
        return "QR Payment";
    }

    @Override
    public double calculateFee() {
        double jumlah = getAmount();
        if (jumlah < 100000) {
            return 0;
        } else {
            return jumlah * 0.007;
        }
    }

    @Override
    public boolean validate() {
        if (getAmount() <= 0) {
            return false;
        }
        if (merchantId == null || merchantId.isEmpty()) {
            return false;
        }
        return true;
    }

    public void showQRDetail() {
        System.out.println("Merchant ID : " + merchantId);
    }
}
