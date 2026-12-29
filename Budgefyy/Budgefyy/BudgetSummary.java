import java.io.Serializable;

public record BudgetSummary(
        int year,
        int month,
        double income,
        double totalSpent,
        double balance
) implements Serializable {}
