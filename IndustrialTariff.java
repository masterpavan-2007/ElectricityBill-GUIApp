/** Factories tariff (illustrative rates for academic use). */
public class IndustrialTariff extends Tariff {
    public IndustrialTariff() {
        super(new double[]{500, 1000, Double.POSITIVE_INFINITY},
              new double[]{7.50, 9.00, 10.50});
    }

    @Override public String getName() { return "Industrial"; }
    @Override public double getFixedCharge() { return 300.0; }
}
