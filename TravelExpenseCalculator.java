import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TravelExpenseCalculator extends JFrame implements ActionListener {
    private JTextField travelCostField, accommodationField, miscField, daysField, totalField;

    public TravelExpenseCalculator() {
        setTitle("Travel Expense Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Travel Cost:"));
        travelCostField = new JTextField();
        add(travelCostField);

        add(new JLabel("Accommodation per night:"));
        accommodationField = new JTextField();
        add(accommodationField);

        add(new JLabel("Miscellaneous per day:"));
        miscField = new JTextField();
        add(miscField);

        add(new JLabel("Number of days:"));
        daysField = new JTextField();
        add(daysField);

        add(new JLabel("Total Expense:"));
        totalField = new JTextField();
        totalField.setEditable(false);
        add(totalField);

        JButton calcButton = new JButton("Calculate");
        calcButton.addActionListener(this);
        add(calcButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double travelCost = Double.parseDouble(travelCostField.getText());
            double accommodation = Double.parseDouble(accommodationField.getText());
            double misc = Double.parseDouble(miscField.getText());
            int days = Integer.parseInt(daysField.getText());

            double total = travelCost + (accommodation * days) + (misc * days);
            totalField.setText(String.format("%.2f", total));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for all fields.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TravelExpenseCalculator().setVisible(true);
        });
    }
}
