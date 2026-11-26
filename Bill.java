import java.util.ArrayList;
import java.util.List;

/** Holds the calculated result of one bill. */
public class Bill {
    private final Customer customer;
    private final List<String> slabLines = new ArrayList<>();
    private double energyCharge, fixedCharge, duty;

    public Bill(Customer customer) { this.customer = customer; }

    public void addSlabLine(double units, double rate, double cost) {
        slabLines.add(String.format("  %6.0f units x Rs %5.2f = Rs %9.2f", units, rate, cost));
    }
    public void setCharges(double energy, double fixed, double duty) {
        this.energyCharge = energy;
        this.fixedCharge = fixed;
        this.duty = duty;
    }
    public Customer getCustomer() { return customer; }
    public double getTotal()      { return energyCharge + fixedCharge + duty; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("======== ELECTRICITY BILL ========\n");
        sb.append("Consumer Name : ").append(customer.getName()).append('\n');
        sb.append("Consumer ID   : ").append(customer.getConsumerId()).append('\n');
        sb.append("Category      : ").append(customer.getType()).append('\n');
        sb.append("Units Used    : ").append(customer.getUnitsConsumed()).append("\n\n");
        sb.append("Slab-wise Energy Charges:\n");
        for (String line : slabLines) sb.append(line).append('\n');
        sb.append("\n");
        sb.append(String.format("Energy Charge   : Rs %9.2f%n", energyCharge));
        sb.append(String.format("Fixed Charge    : Rs %9.2f%n", fixedCharge));
        sb.append(String.format("Electricity Duty: Rs %9.2f%n", duty));
        sb.append("----------------------------------\n");
        sb.append(String.format("TOTAL PAYABLE   : Rs %9.2f%n", getTotal()));
        return sb.toString();
    }
}
