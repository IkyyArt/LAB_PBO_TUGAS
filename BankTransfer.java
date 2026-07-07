// =====================================================
// [KRITERIA: Hierarki class benar — IS-A relationship logis]
// BankTransfer extends Payment → "BankTransfer IS-A Payment" ✓
//
// [KRITERIA M4: Method overriding benar]
// BankTransfer meng-override 3 method dari Payment:
//   - getPaymentMethod() → return "Bank Transfer"
//   - calculateFee()     → flat Rp 2.500
//   - validate()         → cek amount, bankName, dan accountNumber tidak null
// =====================================================

public class BankTransfer extends Payment {

    private String bankName;
    private String accountNumber;

    public BankTransfer(String paymentId, double amount, String description,
                        String bankName, String accountNumber) {
        super(paymentId, amount, description);
        this.bankName      = bankName;
        this.accountNumber = accountNumber;
    }

    public String getBankName()      { return bankName; }
    public String getAccountNumber() { return accountNumber; }

    @Override
    public String getPaymentMethod() {
        return "Bank Transfer";
    }

    @Override
    public double calculateFee() {
        return 2500;
    }

    @Override
    public boolean validate() {
        if (getAmount() <= 0) {
            return false;
        }
        if (bankName == null || bankName.isEmpty()) {
            return false;
        }
        if (accountNumber == null || accountNumber.isEmpty()) {
            return false;
        }
        return true;
    }

    public void showBankDetail() {
        System.out.println("Bank    : " + bankName);
        System.out.println("No. Rek : " + accountNumber);
    }
}
