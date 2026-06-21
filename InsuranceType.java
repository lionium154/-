public abstract class InsuranceType {
    protected String name;
    protected double monthlyPayment;
    protected int durationMonths;
    protected double maxCompensation;
    protected double franchise;
    protected int baseDemand;

    protected int activePolicies;
    protected int soldThisMonth;
    protected int casesThisMonth;
    protected double payoutsThisMonth;
    protected double incomeThisMonth;

    public InsuranceType(String name, double monthlyPayment, int durationMonths,
                         double maxCompensation, double franchise, int baseDemand) {
        this.name = name;
        this.monthlyPayment = monthlyPayment;
        this.durationMonths = durationMonths;
        this.maxCompensation = maxCompensation;
        this.franchise = franchise;
        this.baseDemand = baseDemand;

        this.activePolicies = 0;
        this.soldThisMonth = 0;
        this.casesThisMonth = 0;
        this.payoutsThisMonth = 0;
        this.incomeThisMonth = 0;
    }

    public int calculateDemand() {
        double totalCost = getTotalCost();

        if (totalCost <= 0 || maxCompensation <= 0) {
            return 0;
        }

        double attractiveness = maxCompensation / totalCost;

        if (attractiveness > 10) {
            return baseDemand;
        } else if (attractiveness > 5) {
            return (int) (baseDemand * 0.8);
        } else {
            return (int) (baseDemand * 0.5);
        }
    }

    // Этот метод будет переопределяться в дочерних классах
    public abstract double getRiskCoefficient();

    public void resetMonthlyStatistics() {
        this.soldThisMonth = 0;
        this.casesThisMonth = 0;
        this.payoutsThisMonth = 0;
        this.incomeThisMonth = 0;
    }

    public void addActivePolicies(int count) {
        this.activePolicies += count;
    }

    public void addSoldThisMonth(int count) {
        this.soldThisMonth += count;
    }

    public void addCasesThisMonth(int count) {
        this.casesThisMonth += count;
    }

    public void addPayoutsThisMonth(double amount) {
        this.payoutsThisMonth += amount;
    }

    public void addIncomeThisMonth(double amount) {
        this.incomeThisMonth += amount;
    }

    public String getName() {
        return name;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public double getMaxCompensation() {
        return maxCompensation;
    }

    public void setMaxCompensation(double maxCompensation) {
        this.maxCompensation = maxCompensation;
    }

    public double getFranchise() {
        return franchise;
    }

    public void setFranchise(double franchise) {
        this.franchise = franchise;
    }

    public int getBaseDemand() {
        return baseDemand;
    }

    public void setBaseDemand(int baseDemand) {
        this.baseDemand = baseDemand;
    }

    public double getTotalCost() {
        return monthlyPayment * durationMonths;
    }

    public int getActivePolicies() {
        return activePolicies;
    }

    public void setActivePolicies(int activePolicies) {
        this.activePolicies = activePolicies;
    }

    public int getSoldThisMonth() {
        return soldThisMonth;
    }

    public void setSoldThisMonth(int soldThisMonth) {
        this.soldThisMonth = soldThisMonth;
    }

    public int getCasesThisMonth() {
        return casesThisMonth;
    }

    public void setCasesThisMonth(int casesThisMonth) {
        this.casesThisMonth = casesThisMonth;
    }

    public double getPayoutsThisMonth() {
        return payoutsThisMonth;
    }

    public void setPayoutsThisMonth(double payoutsThisMonth) {
        this.payoutsThisMonth = payoutsThisMonth;
    }

    public double getIncomeThisMonth() {
        return incomeThisMonth;
    }

    public void setIncomeThisMonth(double incomeThisMonth) {
        this.incomeThisMonth = incomeThisMonth;
    }
}