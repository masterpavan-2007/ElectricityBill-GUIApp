import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Swing GUI for the Electricity Bill Calculator.
 * Uses: JFrame, BorderLayout, GridBagLayout, JComboBox, JTable,
 * ActionListener event handling and input validation.
 */
public class ElectricityBillApp extends JFrame {
    private final JTextField nameField = new JTextField(15);
    private final JTextField idField = new JTextField(15);
    private final JTextField unitsField = new JTextField(15);
    private final JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Residential", "Commercial"});
    private final JTextArea billArea = new JTextArea(16, 34);
    private final DefaultTableModel historyModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Type", "Units", "Total (Rs)"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    public ElectricityBillApp() {
        super("Electricity Bill Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(buildInputPanel(), BorderLayout.WEST);
        add(buildOutputPanel(), BorderLayout.CENTER);
        add(buildHistoryPanel(), BorderLayout.SOUTH);
        getRootPane().setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel buildInputPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder("Consumer Details"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        String[] labels = {"Consumer Name:", "Consumer ID:", "Units Consumed:", "Category:"};
        Component[] fields = {nameField, idField, unitsField, typeBox};
        for (int i = 0; i < labels.length; i++) {
            g.gridx = 0; g.gridy = i;
            p.add(new JLabel(labels[i]), g);
            g.gridx = 1;
            p.add(fields[i], g);
        }

        JButton calc = new JButton("Calculate Bill");
        JButton reset = new JButton("Reset");
        JButton exit = new JButton("Exit");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        buttons.add(calc); buttons.add(reset); buttons.add(exit);
        g.gridx = 0; g.gridy = labels.length; g.gridwidth = 2;
        g.anchor = GridBagConstraints.CENTER;
        p.add(buttons, g);

        // Event handling
        calc.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { calculate(); }
        });
        reset.addActionListener(e -> resetForm());
        exit.addActionListener(e -> System.exit(0));
        return p;
    }

    private JScrollPane buildOutputPanel() {
        billArea.setEditable(false);
        billArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(billArea);
        sp.setBorder(BorderFactory.createTitledBorder("Bill"));
        return sp;
    }

    private JScrollPane buildHistoryPanel() {
        JTable table = new JTable(historyModel);
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(700, 120));
        sp.setBorder(BorderFactory.createTitledBorder("Bill History"));
        return sp;
    }

    private void calculate() {
        String name = nameField.getText().trim();
        String id = idField.getText().trim();
        if (name.isEmpty() || id.isEmpty() || unitsField.getText().trim().isEmpty()) {
            error("Please fill in all fields.");
            return;
        }
        int units;
        try {
            units = Integer.parseInt(unitsField.getText().trim());
        } catch (NumberFormatException ex) {
            error("Units must be a whole number.");
            return;
        }
        if (units < 0) {
            error("Units cannot be negative.");
            return;
        }

        // Polymorphism: reference of type Customer, object chosen at runtime
        Customer customer = typeBox.getSelectedItem().equals("Residential")
                ? new ResidentialCustomer(name, id, units)
                : new CommercialCustomer(name, id, units);

        Bill bill = customer.generateBill();
        billArea.setText(bill.toString());
        historyModel.addRow(new Object[]{id, name, customer.getType(), units,
                String.format("%.2f", bill.getTotal())});
    }

    private void resetForm() {
        nameField.setText(""); idField.setText(""); unitsField.setText("");
        typeBox.setSelectedIndex(0);
        billArea.setText("");
        nameField.requestFocus();
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ElectricityBillApp().setVisible(true));
    }
}
