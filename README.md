# Electricity Bill Calculator (Java Swing)

CIE-2 Activity-6 – OOP GUI Application, S.Y. B.Tech (IT)

## About
A desktop GUI application that calculates an electricity bill from the units consumed, using slab-based tariffs for Residential and Commercial consumers. Every calculation is added to a bill history table.

## Concepts Used
- **OOP:** abstraction (`Customer`), inheritance (`ResidentialCustomer`, `CommercialCustomer`), polymorphism (tariff chosen at runtime), encapsulation (private fields + getters), template method (`generateBill()`)
- **GUI:** AWT/Swing (`JFrame`, `JPanel`, `JTextField`, `JComboBox`, `JTextArea`, `JTable`, `JOptionPane`)
- **Layout managers:** `BorderLayout`, `GridBagLayout`, `FlowLayout`
- **Event handling:** `ActionListener` (anonymous class and lambdas)
- **Validation:** empty fields, non-numeric and negative units

## Tariff
| Category | Slabs (Rs/unit) | Fixed charge | Duty |
|---|---|---|---|
| Residential | 0-100: 3.50, 101-200: 5.00, 201-300: 7.00, 300+: 9.00 | Rs 50 | 5% |
| Commercial | 0-100: 6.00, 101-300: 8.00, 300+: 10.00 | Rs 150 | 8% |

Duty = (energy charge + fixed charge) x duty rate.

Example (Residential, 250 units): 350 + 500 + 350 = 1200; fixed 50; duty 62.50; **total Rs 1312.50**.

## Files
- `Customer.java` – abstract base class
- `ResidentialCustomer.java`, `CommercialCustomer.java` – subclasses
- `Bill.java` – bill result and formatting
- `ElectricityBillApp.java` – GUI and `main`

## How to Run
Requires JDK 8 or later.
```
javac *.java
java ElectricityBillApp
```

## Output
See `Output_Screenshots.pdf`.
