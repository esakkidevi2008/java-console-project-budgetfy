import java.io.Serializable;
import java.util.EnumMap;
import java.util.Map;

public class BudgetPlan implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int year;
    private final int month;
    private double income;
    private final EnumMap<Category, Double> limits = new EnumMap<>(Category.class);

    public BudgetPlan(int year, int month, double income) {
        if (year < 1900 || year > 2100) {
            throw new IllegalArgumentException("Year must be between 1900 and 2100");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative");
        }
        this.year = year;
        this.month = month;
        this.income = income;
        for (Category c : Category.values()) {
            limits.put(c, 0.0);
        }
    }

    public int getYear() { return year; }
    public int getMonth() { return month; }
    public double getIncome() { return income; }
    public Map<Category, Double> getLimits() { return limits; }

    public void setIncome(double income) {
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative");
        }
        this.income = income;
    }

    public void setLimit(Category category, double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Spending cannot be negative");
        }
        limits.put(category, amount);
    }

    public double getTotalSpent() {
        double sum = 0;
        for (double v : limits.values()) {
            sum += v;
        }
        return sum;
    }

    public double getBalance() {
        return income - getTotalSpent();
    }

    public BudgetSummary toSummary() {
        return new BudgetSummary(year, month, income, getTotalSpent(), getBalance());
    }
}
