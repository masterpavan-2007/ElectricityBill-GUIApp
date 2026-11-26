/** Household consumer with lower slab rates. */
public class ResidentialCustomer extends Customer {
    public ResidentialCustomer(String name, String id, int units) {
        super(name, id, units);
    }
    @Override public String getType() { return "Residential"; }
    @Override protected double[][] getSlabs() {
        return new double[][]{
            {100, 3.50}, {200, 5.00}, {300, 7.00}, {Double.MAX_VALUE, 9.00}
        };
    }
    @Override protected double getFixedCharge() { return 50.0; }
    @Override protected double getDutyRate()    { return 0.05; }
}
