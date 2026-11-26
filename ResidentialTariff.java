/** Household tariff (illustrative rates for academic use). */
public class ResidentialTariff extends Tariff {
    public ResidentialTariff() {
        super(new double[]{100, 300, 500, Double.POSITIVE_INFINITY},
              new double[]{4.50, 7.00, 9.50, 11.00});
    }

    @Override public String getName() { return "Residential"; }
    @Override public double getFixedCharge() { return 50.0; }
}
