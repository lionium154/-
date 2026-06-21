public class HealthInsurance extends InsuranceType {

    public HealthInsurance(double monthlyPayment, int durationMonths,
                           double maxCompensation, double franchise, int baseDemand) {
        super("Медицинское страхование", monthlyPayment, durationMonths, maxCompensation, franchise, baseDemand);
    }

    public double getRiskCoefficient() {
        return 0.10;
    }

    public int calculateDemand() {
        int demand = super.calculateDemand();

        // Медицинская страховка обычно более востребована
        return (int) (demand * 1.15);
    }
}