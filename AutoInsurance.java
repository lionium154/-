public class AutoInsurance extends InsuranceType {

    public AutoInsurance(double monthlyPayment, int durationMonths,
                         double maxCompensation, double franchise, int baseDemand) {
        super("Автострахование", monthlyPayment, durationMonths, maxCompensation, franchise, baseDemand);
    }
    public double getRiskCoefficient() {
        return 0.07;
    }
    public int calculateDemand() {
        return super.calculateDemand();
    }
}