import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        BudgetService service = new BudgetService();

        while (true) {
            System.out.println("\n1. Create budget");
            System.out.println("2. View budget (Month & Year)");
            System.out.println("3. View all budgets");
            System.out.println("4. Update budget (Month & Year)");
            System.out.println("5. Delete budget (Month & Year)");
            System.out.println("6. Exit");
            String choice = ask("Choice: ");

            try {
                switch (choice) {
                    case "1" -> {
                        int year = Integer.parseInt(ask("Year: "));
                        int month = Integer.parseInt(ask("Month (1-12): "));
                        if (service.find(year, month) != null) {
                            System.out.println("Budget already exists for " + BudgetService.format(year, month));
                            break;
                        }
                        double income = Double.parseDouble(ask("Monthly income: "));
                        BudgetPlan plan = new BudgetPlan(year, month, income);
                        for (Category c : Category.values()) {
                            double val = Double.parseDouble(ask("  " + c + " (" + c.getBucket() + "): "));
                            plan.setLimit(c, val);
                        }
                        service.saveOrReplace(plan, false);
                        service.printPlan(plan);
                    }
                    case "2" -> {
                        int year = Integer.parseInt(ask("Year: "));
                        int month = Integer.parseInt(ask("Month (1-12): "));
                        BudgetPlan plan = service.find(year, month);
                        if (plan == null) {
                            System.out.println("No budget plan found for " + BudgetService.format(year, month));
                        } else {
                            service.printPlan(plan);
                        }
                    }
                    case "3" -> {
                        List<BudgetPlan> plans = service.all();
                        if (plans.isEmpty()) {
                            System.out.println("No budget plans saved.");
                        } else {
                            for (BudgetPlan p : plans) {
                                service.printPlan(p);
                            }
                        }
                    }
                    case "4" -> {
                        int year = Integer.parseInt(ask("Year: "));
                        int month = Integer.parseInt(ask("Month (1-12): "));
                        BudgetPlan plan = service.find(year, month);
                        if (plan == null) {
                            System.out.println("No budget plan found for " + BudgetService.format(year, month));
                            break;
                        }
                        String incInput = ask("New income (current " + plan.getIncome() + ", Enter to keep): ");
                        if (!incInput.isEmpty()) {
                            plan.setIncome(Double.parseDouble(incInput));
                        }
                        for (Category c : Category.values()) {
                            double cur = plan.getLimits().get(c);
                            String valInput = ask("  " + c + " (current " + cur + ", Enter to keep): ");
                            if (!valInput.isEmpty()) {
                                plan.setLimit(c, Double.parseDouble(valInput));
                            }
                        }
                        service.saveOrReplace(plan, true);
                        service.printPlan(plan);
                    }
                    case "5" -> {
                        int year = Integer.parseInt(ask("Year: "));
                        int month = Integer.parseInt(ask("Month (1-12): "));
                        if (service.delete(year, month)) {
                            System.out.println("Deleted " + BudgetService.format(year, month));
                        } else {
                            System.out.println("No budget plan found for " + BudgetService.format(year, month));
                        }
                    }
                    case "6" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
