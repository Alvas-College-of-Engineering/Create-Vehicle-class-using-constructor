import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VehicleManagementGUI extends JFrame implements ActionListener {

    JLabel titleLabel, idLabel, modelLabel, typeLabel, priceLabel;
    JTextField idField, modelField, typeField, priceField;
    JButton submitButton, clearButton;
    JTextArea outputArea;

    VehicleManagementGUI() {

        setTitle("Vehicle Management System");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title
        titleLabel = new JLabel("VEHICLE MANAGEMENT SYSTEM");
        titleLabel.setBounds(80, 20, 350, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        add(titleLabel);

        // Vehicle ID
        idLabel = new JLabel("Vehicle ID:");
        idLabel.setBounds(50, 80, 100, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(180, 80, 200, 25);
        add(idField);

        // Vehicle Model
        modelLabel = new JLabel("Vehicle Model:");
        modelLabel.setBounds(50, 120, 120, 25);
        add(modelLabel);

        modelField = new JTextField();
        modelField.setBounds(180, 120, 200, 25);
        add(modelField);

        // Vehicle Type
        typeLabel = new JLabel("Vehicle Type:");
        typeLabel.setBounds(50, 160, 120, 25);
        add(typeLabel);

        typeField = new JTextField();
        typeField.setBounds(180, 160, 200, 25);
        add(typeField);

        // Vehicle Price
        priceLabel = new JLabel("Vehicle Price:");
        priceLabel.setBounds(50, 200, 120, 25);
        add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(180, 200, 200, 25);
        add(priceField);

        // Submit Button
        submitButton = new JButton("Display Details");
        submitButton.setBounds(80, 260, 140, 35);
        submitButton.addActionListener(this);
        add(submitButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setBounds(250, 260, 120, 35);
        clearButton.addActionListener(this);
        add(clearButton);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setBounds(50, 320, 350, 100);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(outputArea);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submitButton) {

            int id = Integer.parseInt(idField.getText());
            String model = modelField.getText();
            String type = typeField.getText();
            double price = Double.parseDouble(priceField.getText());

            outputArea.setText(
                "+-----------------------------------+\n" +
                "|         VEHICLE DETAILS           |\n" +
                "+-----------------------------------+\n" +
                " Vehicle ID : " + id + "\n" +
                " Model      : " + model + "\n" +
                " Type       : " + type + "\n" +
                " Price      : ₹" + price + "\n" +
                "+-----------------------------------+"
            );
        }

        if (e.getSource() == clearButton) {

            idField.setText("");
            modelField.setText("");
            typeField.setText("");
            priceField.setText("");
            outputArea.setText("");
        }
    }

    public static void main(String[] args) {

        new VehicleManagementGUI();
    }
}