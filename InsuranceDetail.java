public class InsuranceDetail {
    private String name;
    private double income;
    private int sold;
    private int cases;
    private double payouts;
    private int activePolicies;

    public InsuranceDetail(
            String name,
            double income,
            int sold,
            int cases,
            double payouts,
            int activePolicies
    ) {
        this.name = name;
        this.income = income;
        this.sold = sold;
        this.cases = cases;
        this.payouts = payouts;
        this.activePolicies = activePolicies;
    }

    public String getName() {
        return name;
    }

    public double getIncome() {
        return income;
    }

    public int getSold() {
        return sold;
    }

    public int getCases() {
        return cases;
    }

    public double getPayouts() {
        return payouts;
    }

    public int getActivePolicies() {
        return activePolicies;
    }
}