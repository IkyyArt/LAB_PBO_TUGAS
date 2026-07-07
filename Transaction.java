// =====================================================
// CLASS Transaction — Menyimpan data satu transaksi
//
// Setiap kali topUp atau pay, kita buat 1 objek
// Transaction dan simpan ke dalam list riwayat.
// =====================================================

public class Transaction {

    private String transactionId;
    private double amount;
    private String type;
    private String status;
    private String timestamp;

    public Transaction(String transactionId, double amount, String type, String status) {
        this.transactionId = transactionId;
        this.amount        = amount;
        this.type          = type;
        this.status        = status;

        this.timestamp = java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount()        { return amount; }
    public String getType()          { return type; }
    public String getStatus()        { return status; }
    public String getTimestamp()     { return timestamp; }

    @Override
    public String toString() {
        String simbol = type.equals("TOPUP") ? "+" : "-";
        String icon = status.equals("SUCCESS") ? "OK" : "GAGAL";

        return String.format("[%s] %s | %s%s | Rp %,.0f | %s",
            icon, transactionId, simbol, type, amount, timestamp);
    }
}
