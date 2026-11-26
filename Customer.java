/**
 * Abstract base class for every electricity consumer.
 * Demonstrates: abstraction, encapsulation, template method.
 */
public abstract class Customer {
    private final String name;
    private final String consumerId;
    private final int unitsConsumed;

    public Customer(String name, String consumerId, int unitsConsumed) {
        this.name = name;
        this.consumerId = consumerId;
        this.unitsConsumed = unitsConsumed;
    }

    public String getName()       { return name; }
    public String getConsumerId() { return consumerId; }
    public int getUnitsConsumed() { return unitsConsumed; }

    /** Each customer type defines its own tariff (polymorphism). */
    public abstract String getType();
    protected abstract double[][] getSlabs();      // {upper limit, rate per unit}
    protected abstract double getFixedCharge();
    protected abstract double getDutyRate();       // e.g. 0.05 = 5%

    /** Template method: same algorithm, tariff supplied by subclass. */
    public Bill generateBill() {
        Bill bill = new Bill(this);
        double remaining = unitsConsumed;
        double lower = 0;
        double energy = 0;
        for (double[] slab : getSlabs()) {
            if (remaining <= 0) break;
            double slabUnits = Math.min(remaining, slab[0] - lower);
            double cost = slabUnits * slab[1];
            bill.addSlabLine(slabUnits, slab[1], cost);
            energy += cost;
            remaining -= slabUnits;
            lower = slab[0];
        }
        double fixed = getFixedCharge();
        double duty = (energy + fixed) * getDutyRate();
        bill.setCharges(energy, fixed, duty);
        return bill;
    }
}
