/** Shops and offices tariff (illustrative rates for academic use). */
public class CommercialTariff extends Tariff {
    public CommercialTariff() {
        super(new double[]{200, Double.POSITIVE_INFINITY},
              new double[]{8.00, 11.50});
    }

    @Override public String getName() { return "Commercial"; }
    @Override public double getFixedCharge() { return 150.0; }
}
