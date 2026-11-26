/** Shop / office consumer with higher slab rates. */
public class CommercialCustomer extends Customer {
    public CommercialCustomer(String name, String id, int units) {
        super(name, id, units);
    }
    @Override public String getType() { return "Commercial"; }
    @Override protected double[][] getSlabs() {
        return new double[][]{
            {100, 6.00}, {300, 8.00}, {Double.MAX_VALUE, 10.00}
        };
    }
    @Override protected double getFixedCharge() { return 150.0; }
    @Override protected double getDutyRate()    { return 0.08; }
}
