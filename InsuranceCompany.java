import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class InsuranceCompany {
    private double initialCapital;
    private double capital;
    private double taxRate;
    private int month;
    private boolean bankrupt;

    private Map<String, InsuranceType> insuranceTypes;
    private List<MonthData> history;

    private Random random;

    public InsuranceCompany() {
        this(1_000_000, 0.13);
    }

    public InsuranceCompany(double initialCapital, double taxRate) {
        this.initialCapital = initialCapital;
        this.capital = initialCapital;
        this.taxRate = taxRate;
        this.month = 0;
        this.bankrupt = false;

        this.insuranceTypes = new LinkedHashMap<>();
        this.history = new ArrayList<>();
        this.random = new Random();

        createDefaultInsuranceTypes();
    }

    private void createDefaultInsuranceTypes() {
        insuranceTypes.put(
                "auto",
                new AutoInsurance(
                        5000,
                        12,
                        500000,
                        30000,
                        100
                )
        );

        insuranceTypes.put(
                "health",
                new HealthInsurance(
                        3500,
                        12,
                        300000,
                        10000,
                        130
                )
        );

        insuranceTypes.put(
                "property",
                new PropertyInsurance(
                        7000,
                        12,
                        1_000_000,
                        50000,
                        70
                )
        );

        insuranceTypes.put(
                "travel",
                new TravelInsurance(
                        1500,
                        3,
                        100000,
                        5000,
                        160
                )
        );
    }

    public MonthData simulateMonth() {
        if (bankrupt) {
            return null;
        }

        month++;

        double capitalBefore = capital;
        double totalIncome = 0;
        double totalPayouts = 0;

        Map<String, InsuranceDetail> details = new LinkedHashMap<>();

        for (InsuranceType insurance : insuranceTypes.values()) {
            insurance.resetMonthlyStatistics();

            int demand = insurance.calculateDemand();

            int sold = calculateSoldPolicies(demand);
            insurance.addSoldThisMonth(sold);
            insurance.addActivePolicies(sold);

            double income = insurance.getActivePolicies() * insurance.getMonthlyPayment();
            insurance.addIncomeThisMonth(income);
            totalIncome += income;

            int cases = calculateInsuranceCases(insurance);
            insurance.addCasesThisMonth(cases);

            double payouts = calculatePayouts(insurance, cases);
            insurance.addPayoutsThisMonth(payouts);
            totalPayouts += payouts;

            InsuranceDetail detail = new InsuranceDetail(
                    insurance.getName(),
                    income,
                    sold,
                    cases,
                    payouts,
                    insurance.getActivePolicies()
            );

            details.put(insurance.getName(), detail);
        }

        double tax = totalIncome * taxRate;

        capital = capital + totalIncome - totalPayouts - tax;

        if (capital < 0) {
            bankrupt = true;
        }

        double capitalAfter = capital;
        double capitalChange = capitalAfter - capitalBefore;

        MonthData monthData = new MonthData(
                month,
                capitalBefore,
                capitalAfter,
                capitalChange,
                tax,
                totalIncome,
                totalPayouts,
                details,
                bankrupt
        );

        history.add(monthData);

        return monthData;
    }

    private int calculateSoldPolicies(int demand) {
        if (demand <= 0) {
            return 0;
        }

        double salesCoefficient = 0.6 + random.nextDouble() * 0.4;

        return (int) (demand * salesCoefficient);
    }

    private int calculateInsuranceCases(InsuranceType insurance) {
        int cases = 0;

        for (int i = 0; i < insurance.getActivePolicies(); i++) {
            if (random.nextDouble() < insurance.getRiskCoefficient()) {
                cases++;
            }
        }

        return cases;
    }

    private double calculatePayouts(InsuranceType insurance, int cases) {
        double payouts = 0;

        for (int i = 0; i < cases; i++) {
            double damage = insurance.getMaxCompensation() * random.nextDouble();
            double payout = damage - insurance.getFranchise();

            if (payout < 0) {
                payout = 0;
            }

            if (payout > insurance.getMaxCompensation()) {
                payout = insurance.getMaxCompensation();
            }

            payouts += payout;
        }

        return payouts;
    }

    public boolean setInitialCapital(double initialCapital) {
        if (month > 0) {
            return false;
        }

        this.initialCapital = initialCapital;
        this.capital = initialCapital;

        return true;
    }

    public double getInitialCapital() {
        return initialCapital;
    }

    public double getCapital() {
        return capital;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        if (taxRate < 0) {
            taxRate = 0;
        }

        this.taxRate = taxRate;
    }

    public int getMonth() {
        return month;
    }

    public boolean isBankrupt() {
        return bankrupt;
    }

    public Map<String, InsuranceType> getInsuranceTypes() {
        return insuranceTypes;
    }

    public List<MonthData> getHistory() {
        return history;
    }
}