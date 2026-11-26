/** Service class: validates input and creates a Bill. */
public class BillCalculator {

    public Tariff getTariff(String category) {
        switch (category) {
            case "Commercial": return new CommercialTariff();
            case "Industrial": return new IndustrialTariff();
            default:           return new ResidentialTariff();
        }
    }

    public Bill generateBill(Customer customer, String category, String prevText, String currText)
            throws InvalidReadingException {
        if (customer.getConsumerId().isBlank() || customer.getName().isBlank()
                || customer.getMeterNumber().isBlank()) {
            throw new InvalidReadingException("Consumer ID, Name and Meter Number are required.");
        }
        int previous = parseReading(prevText, "Previous reading");
        int current = parseReading(currText, "Current reading");
        if (current < previous) {
            throw new InvalidReadingException("Current reading cannot be less than previous reading.");
        }
        return new Bill(customer, getTariff(category), previous, current);
    }

    private int parseReading(String text, String label) throws InvalidReadingException {
        try {
            int value = Integer.parseInt(text.trim());
            if (value < 0) {
                throw new InvalidReadingException(label + " cannot be negative.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidReadingException(label + " must be a whole number.");
        }
    }
}
