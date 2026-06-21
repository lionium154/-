public class TravelInsurance extends InsuranceType {

    public TravelInsurance(double monthlyPayment, int durationMonths,
                           double maxCompensation, double franchise, int baseDemand) {
        super("Туристическое страхование", monthlyPayment, durationMonths, maxCompensation, franchise, baseDemand);
    }
    public double getRiskCoefficient() {
        return 0.03;
    }
    public int calculateDemand() {
        int demand = super.calculateDemand();

        // Туристическая страховка дешевле, поэтому спрос немного выше
        return (int) (demand * 1.1);
    }
}