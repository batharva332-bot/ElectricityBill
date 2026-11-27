
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ElectricityBillCalculator extends JFrame
        implements ActionListener {

    JTextField nameField, idField, unitsField;
    JComboBox<String> categoryBox;
    JTextArea resultArea;

    JButton calculateButton, resetButton;

    ElectricityBillCalculator() {

        setTitle("Electricity Bill Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "ELECTRICITY BILL CALCULATOR",
                JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 22));

        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        panel.add(new JLabel("Consumer Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Consumer ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Units Consumed:"));
        unitsField = new JTextField();
        panel.add(unitsField);

        panel.add(new JLabel("Consumer Category:"));

        String[] categories = {"Residential", "Commercial"};

        categoryBox = new JComboBox<>(categories);
        panel.add(categoryBox);

        calculateButton = new JButton("Calculate Bill");
        resetButton = new JButton("Reset");

        calculateButton.addActionListener(this);
        resetButton.addActionListener(this);

        panel.add(calculateButton);
        panel.add(resetButton);

        add(panel, BorderLayout.CENTER);

        resultArea = new JTextArea(10, 30);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculateButton) {

            try {

                String name = nameField.getText();
                String id = idField.getText();

                double units = Double.parseDouble(
                        unitsField.getText());

                if (name.trim().isEmpty() ||
                    id.trim().isEmpty() || units < 0) {

                    JOptionPane.showMessageDialog(
                            this, "Please enter valid details!");

                    return;
                }

                String category =
                        (String) categoryBox.getSelectedItem();

                double bill;

                if (units <= 100) {
                    bill = units * 3;
                }
                else if (units <= 200) {
                    bill = (100 * 3) +
                           (units - 100) * 5;
                }
                else if (units <= 300) {
                    bill = (100 * 3) +
                           (100 * 5) +
                           (units - 200) * 7;
                }
                else {
                    bill = (100 * 3) +
                           (100 * 5) +
                           (100 * 7) +
                           (units - 300) * 8;
                }

                if (category.equals("Commercial")) {
                    bill = bill * 1.20;
                }

                resultArea.setText(
                        "------ ELECTRICITY BILL ------\n\n" +
                        "Consumer Name : " + name + "\n" +
                        "Consumer ID   : " + id + "\n" +
                        "Category      : " + category + "\n" +
                        "Units Used    : " + units + " kWh\n\n" +
                        "Base Bill     : ₹" +
                        String.format("%.2f", bill /
                        (category.equals("Commercial") ? 1.20 : 1.0)) +
                        "\n" +
                        "Total Bill    : ₹" +
                        String.format("%.2f", bill) +
                        "\n\n-------------------------------"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this, "Please enter valid numeric units!");

            }

        }

        if (e.getSource() == resetButton) {

            nameField.setText("");
            idField.setText("");
            unitsField.setText("");
            categoryBox.setSelectedIndex(0);
            resultArea.setText("");

        }
    }

    public static void main(String[] args) {

        new ElectricityBillCalculator();

    }
}
