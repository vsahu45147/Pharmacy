package PMS;

import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PharmacyManagementSystem extends JFrame {
    private DatabaseService databaseService;
    private JTable medicineTable;
    private DefaultTableModel tableModel;

    public PharmacyManagementSystem() {
        databaseService = new DatabaseService();

        setTitle("Pharmacy Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[] { "ID", "Name", "Manufacturer", "Quantity", "Price" }, 0);
        medicineTable = new JTable(tableModel);
        add(new JScrollPane(medicineTable), BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(2, 1));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        JTextField nameField = new JTextField();
        JTextField manufacturerField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField priceField = new JTextField();

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Manufacturer:"));
        inputPanel.add(manufacturerField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);

        panel.add(inputPanel);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel);
        add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String manufacturer = manufacturerField.getText();
            int quantity = Integer.parseInt(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());
            Medicine medicine = new Medicine(0, name, manufacturer, quantity, price);
            databaseService.addMedicine(medicine);
            refreshTable();
        });

        updateButton.addActionListener(e -> {
            int selectedRow = medicineTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                String name = nameField.getText();
                String manufacturer = manufacturerField.getText();
                int quantity = Integer.parseInt(quantityField.getText());
                double price = Double.parseDouble(priceField.getText());
                Medicine medicine = new Medicine(id, name, manufacturer, quantity, price);
                databaseService.updateMedicine(medicine);
                refreshTable();
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = medicineTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                databaseService.deleteMedicine(id);
                refreshTable();
            }
        });

        refreshButton.addActionListener(e -> refreshTable());

        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        ResultSet rs = databaseService.getAllMedicines();
        try {
            while (rs != null && rs.next()) {
                tableModel.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("manufacturer"),
                        rs.getInt("quantity"),
                        rs.getDouble("price")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
