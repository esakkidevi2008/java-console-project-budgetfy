import java.util.List;

public class BudgetService {
    private final FileRepository<BudgetPlan> repo = new FileRepository<>();

    public BudgetPlan find(int year, int month) {
        for (BudgetPlan plan : repo.load()) {
            if (plan.getYear() == year && plan.getMonth() == month) {
                return plan;
            }
        }
        return null;
    }

    public void saveOrReplace(BudgetPlan plan, boolean allowReplace) {
        List<BudgetPlan> plans = repo.load();
        int existingIndex = -1;
        for (int i = 0; i < plans.size(); i++) {
            BudgetPlan p = plans.get(i);
            if (p.getYear() == plan.getYear() && p.getMonth() == plan.getMonth()) {
                existingIndex = i;
                break;
            }
        }

        if (existingIndex >= 0 && !allowReplace) {
            System.out.println("Budget already exists for " + format(plan.getYear(), plan.getMonth()) + ". Use Update.");
            return;
        }

        if (existingIndex >= 0) {
            plans.set(existingIndex, plan);
        } else {
            plans.add(plan);
        }
        repo.save(plans);
    }

    public boolean delete(int year, int month) {
        List<BudgetPlan> plans = repo.load();
        boolean removed = plans.removeIf(p -> p.getYear() == year && p.getMonth() == month);
        if (removed) {
            repo.save(plans);
        }
        return removed;
    }

    public List<BudgetPlan> all() {
        return repo.load();
    }

    public void printPlan(BudgetPlan plan) {
        BudgetSummary s = plan.toSummary();
        System.out.printf("%n Budget: %s %n", format(s.year(), s.month()));
        System.out.printf("Income: %.2f%n", s.income());
        for (Category c : Category.values()) {
            System.out.printf("  %-15s (%s): %.2f%n", c, c.getBucket(), plan.getLimits().get(c));
        }
        System.out.printf("Total Spent: %.2f | Balance: %.2f%n", s.totalSpent(), s.balance());
        if (s.totalSpent() > s.income()) {
            System.out.println("**Spending is more than income. so reduce the spending.**\nUpdate the Budget");
        }
    }

    public static String format(int year, int month) {
        return String.format("%04d-%02d", year, month);
    }
}
