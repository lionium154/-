import java.util.Map;

public class MonthData {
    private int month;
    private double capitalBefore;
    private double capitalAfter;
    private double capitalChange;
    private double tax;
    private double totalIncome;
    private double totalPayouts;
    private Map<String, InsuranceDetail> insuranceDetails;
    private boolean bankrupt;

    public MonthData(
            int month,
            double capitalBefore,
            double capitalAfter,
            double capitalChange,
            double tax,
            double totalIncome,
            double totalPayouts,
            Map<String, InsuranceDetail> insuranceDetails,
            boolean bankrupt
    ) {
        this.month = month;
        this.capitalBefore = capitalBefore;
        this.capitalAfter = capitalAfter;
        this.capitalChange = capitalChange;
        this.tax = tax;
        this.totalIncome = totalIncome;
        this.totalPayouts = totalPayouts;
        this.insuranceDetails = insuranceDetails;
        this.bankrupt = bankrupt;
    }

    public int getMonth() {
        return month;
    }

    public double getCapitalBefore() {
        return capitalBefore;
    }

    public double getCapitalAfter() {
        return capitalAfter;
    }

    public double getCapitalChange() {
        return capitalChange;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public double getTotalPayouts() {
        return totalPayouts;
    }

    public Map<String, InsuranceDetail> getInsuranceDetails() {
        return insuranceDetails;
    }

    public boolean isBankrupt() {
        return bankrupt;
    }
}