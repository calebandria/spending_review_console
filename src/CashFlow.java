import java.util.ArrayList;
import java.util.Scanner;

public class CashFlow {
    private ArrayList<Entry> entries;
    private int entryCount;
    private ArrayList<DailySpending> spending;
    private int spendingCount;

    private double totalIncome;
    private double totalSpending;

    public CashFlow() {
        this.entries = new ArrayList<>();
        this.entryCount = 0;
        this.totalIncome = 0.0;
        this.spending = new ArrayList<>();
        this.spendingCount = 0;
        this.totalSpending = 0.0;
    }

    public ArrayList<Entry> getEntries() {
        return entries;
    }

    public int getEntryCount() {
        return entryCount;
    }

    public ArrayList<DailySpending> getSpending() {
        return spending;
    }

    public int getSpendingCount() {
        return spendingCount;
    }

    public double getTotalIncome(){
        return totalIncome;
    }

    public double getTotalSpending(){
        return totalSpending;
    }

    public void setEntries(ArrayList<Entry> entries) {
        this.entries = entries;
    }

    public void setEntryCount(int entryCount) {
        this.entryCount = entryCount;
    }

    public void setSpending(ArrayList<DailySpending> spending) {
        this.spending = spending;
    }

    public void setSpendingCount(int spendingCount) {
        this.spendingCount = spendingCount;
    }

    public void setTotalIncome(double totalIncome){
        this.totalIncome = totalIncome;
    }

    public void setTotalSpending(double totalSpending){
        this.totalSpending = totalSpending;
    }

    public Entry menuEntry(){
        String description = "";
        Scanner scanner = new Scanner(System.in);
        System.out.println("Income Entry ");
        System.out.println("Enter description: ");
        description = scanner.nextLine();
        System.out.println("Enter amount: ");
        double amount = scanner.nextDouble();

        return new Entry(java.time.LocalDate.now(), amount, description);
    }

    public DailySpending menuSpending(){
        String reason = "";
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Spending Entry ");
        System.out.println("Enter reason: ");
        reason = scanner.nextLine();
        System.out.println("Enter amount: ");
        double amount = scanner.nextDouble();

        return new DailySpending(java.time.LocalDate.now(), amount, reason);
    }

    public void addEntry(Entry entry) {
        this.entries.add(entry);
        this.entryCount++;
        this.totalIncome += entry.getAmount();
    }

    public void addSpending(DailySpending spending) {
        this.spending.add(spending);
        this.spendingCount++;
        this.totalSpending += spending.getAmount();
    }


    public void showCashFlow(){
        for (Entry entry: entries){
            System.out.println(entry);
        }
        System.out.println("Total Income: " + totalIncome);

        for (DailySpending spend: spending){
            System.out.println(spend);
        }
        System.out.println("Total Spending: " + totalSpending);

    }



}
