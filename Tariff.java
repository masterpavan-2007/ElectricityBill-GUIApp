/**
 * Abstract base class for all tariff categories.
 * Each subclass supplies its own slabs, rates and fixed charge (polymorphism).
 */
public abstract class Tariff {
    private final double[] slabLimits; // upper limit of each slab (cumulative units)
    private final double[] slabRates;  // rate per unit (Rs) for each slab

    protected Tariff(double[] slabLimits, double[] slabRates) {
        this.slabLimits = slabLimits;
        this.slabRates = slabRates;
    }

    public abstract String getName();

    public abstract double getFixedCharge();

    /** Energy charge computed slab by slab. */
    public double calculateEnergyCharge(int units) {
        double charge = 0;
        double previousLimit = 0;
        for (int i = 0; i < slabLimits.length && units > previousLimit; i++) {
            double unitsInSlab = Math.min(units, slabLimits[i]) - previousLimit;
            charge += unitsInSlab * slabRates[i];
            previousLimit = slabLimits[i];
        }
        return charge;
    }

    /** Human readable slab-wise breakdown used on the bill. */
    public String getSlabBreakdown(int units) {
        StringBuilder sb = new StringBuilder();
        double previousLimit = 0;
        for (int i = 0; i < slabLimits.length && units > previousLimit; i++) {
            double unitsInSlab = Math.min(units, slabLimits[i]) - previousLimit;
            sb.append(String.format("  %4.0f units x Rs %5.2f = Rs %9.2f%n",
                    unitsInSlab, slabRates[i], unitsInSlab * slabRates[i]));
            previousLimit = slabLimits[i];
        }
        return sb.toString();
    }
}
