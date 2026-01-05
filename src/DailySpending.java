import java.time.LocalDate;

public class DailySpending {
    private LocalDate datetime;
    private double amount;
    private String reason;

    public DailySpending(LocalDate datetime, double amount, String reason) {
        this.datetime = datetime;
        this.amount = amount;
        this.reason = reason;
    }

    public LocalDate getDatetime() {
        return datetime;
    }

    public double getAmount() {
        return amount;
    }

    public String getReason() {
        return reason;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDatetime(LocalDate datetime) {
        this.datetime = datetime;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }



    public String toString() {
        return "DailySpending{" +
                "datetime=" + datetime +
                ", amount=" + amount +
                ", reason='" + reason + '\'' +
                '}';
    }
}
