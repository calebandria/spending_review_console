import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        boolean looping = true;
        int choice = -1;
        CashFlow cashFlow = new CashFlow();

        while(looping) {
            System.out.println("-------------------------------");
            System.out.println("Control Money Flow to get the best out of it!");
            System.out.println("Choose what you want to do:");
            System.out.println("1. Add Income Entry");
            System.out.println("2. Add Spending Entry");
            System.out.println("3. View Summary");
            System.out.println("0-Exit");

            Scanner scanner = new Scanner(System.in);
            choice = scanner.nextInt();

            switch (choice){
                case 1:
                    Entry entry = cashFlow.menuEntry();
                    cashFlow.getEntries().add(entry);
                    cashFlow.setEntryCount(cashFlow.getEntryCount() + 1);
                    cashFlow.setTotalIncome(cashFlow.getTotalIncome() + entry.getAmount());
                    System.out.println("Income entry added: " + entry);
                    break;
                case 2:
                    DailySpending spending = cashFlow.menuSpending();
                    cashFlow.getSpending().add(spending);
                    cashFlow.setSpendingCount(cashFlow.getSpendingCount() + 1);
                    cashFlow.setTotalSpending(cashFlow.getTotalSpending() + spending.getAmount());
                    System.out.println("Spending entry added: " + spending);
                    break;
                case 3:
                    System.out.println("Summary:");
                    System.out.println("Total Income: " + cashFlow.getTotalIncome());
                    System.out.println("Total Spending: " + cashFlow.getTotalSpending());
                    System.out.println("Net Cash Flow: " + (cashFlow.getTotalIncome() - cashFlow.getTotalSpending()));
                    System.out.println("Income Entries: " + cashFlow.getEntries());
                    System.out.println("Spending Entries: " + cashFlow.getSpending());
                    break;
                case 0:
                    System.out.println("Exiting the program. Goodbye!");
                    looping = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }

    }
}