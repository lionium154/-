public class PropertyInsurance extends InsuranceType {

    public PropertyInsurance(double monthlyPayment, int durationMonths,
                             double maxCompensation, double franchise, int baseDemand) {
        super("Страхование имущества", monthlyPayment, durationMonths, maxCompensation, franchise, baseDemand);
    }
    public double getRiskCoefficient() {
        return 0.04;}
    public int calculateDemand() {
        return super.calculateDemand();}}