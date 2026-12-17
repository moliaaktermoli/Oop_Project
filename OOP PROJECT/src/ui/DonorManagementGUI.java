package ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Donor;
import service.DonorOperations;
import service.DonorService;

public class DonorManagementGUI extends JFrame {
    private JTextField idField, nameField, mobileField, emailField;
    private JTextField professionField, incomeField, percentageField, donationField;
    private JTable donorTable;
    private DefaultTableModel tableModel;
    private DonorOperations donorService;

    public DonorManagementGUI() {
        donorService = new DonorService();
        setTitle("ClimDonAid - Prepare Today, Protect Tomorrow");
        setSize(1050, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        
        JLabel heading = new JLabel(
            "ClimDonAid - Not Charity, But National Preparedness",
            SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        mainPanel.add(heading, BorderLayout.NORTH);
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Donor Information")
            );

        idField = new JTextField(); 
        nameField = new JTextField();
        mobileField = new JTextField(); 
        emailField = new JTextField();
        professionField = new JTextField(); 
        incomeField = new JTextField();
        percentageField = new JTextField(); 
        donationField = new JTextField();
        percentageField.setEditable(false); 
        donationField.setEditable(false);

        formPanel.add(new JLabel("Donor ID / NID:")); 
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:")); 
        formPanel.add(nameField);
        formPanel.add(new JLabel("Mobile Number:")); 
        formPanel.add(mobileField);
        formPanel.add(new JLabel("Email:")); 
        formPanel.add(emailField);
        formPanel.add(new JLabel("Profession:")); 
        formPanel.add(professionField);
        formPanel.add(new JLabel("Monthly Income (BDT):")); 
        formPanel.add(incomeField);
        formPanel.add(new JLabel("Contribution (%):")); 
        formPanel.add(percentageField);
        formPanel.add(new JLabel("Donation Amount (BDT):")); 
        formPanel.add(donationField);

        JButton calculateButton = new JButton("Calculate Donation");
        JButton addButton = new JButton("Add Donor");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        buttonPanel.add(calculateButton); buttonPanel.add(addButton);
        buttonPanel.add(updateButton); buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton); buttonPanel.add(clearButton);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.add(formPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {"Donor ID", "Name", "Mobile", "Email", "Profession",
                "Monthly Income", "Contribution (%)", "Donation Amount"};
        tableModel = new DefaultTableModel(columns, 0);
        donorTable = new JTable(tableModel);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(new JScrollPane(donorTable), BorderLayout.CENTER);
        add(mainPanel);

        calculateButton.addActionListener(e -> calculateDonation());
        addButton.addActionListener(e -> addDonor());
        updateButton.addActionListener(e -> updateDonor());
        deleteButton.addActionListener(e -> deleteDonor());
        searchButton.addActionListener(e -> searchDonor());
        clearButton.addActionListener(e -> clearFields());

        donorTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && donorTable.getSelectedRow() != -1) {
                int r = donorTable.getSelectedRow();
                idField.setText(tableModel.getValueAt(r, 0).toString());
                nameField.setText(tableModel.getValueAt(r, 1).toString());
                mobileField.setText(tableModel.getValueAt(r, 2).toString());
                emailField.setText(tableModel.getValueAt(r, 3).toString());
                professionField.setText(tableModel.getValueAt(r, 4).toString());
                incomeField.setText(tableModel.getValueAt(r, 5).toString());
                percentageField.setText(tableModel.getValueAt(r, 6).toString());
                donationField.setText(tableModel.getValueAt(r, 7).toString());
            }
        });
        setVisible(true);
    }

    private void calculateDonation() {
        try {
            double income = Double.parseDouble(incomeField.getText());
            double percentage = 0.0;
            // These are the only income rates confirmed in the project plan.
            if (income >= 21000 && income <= 40000) percentage = 0.1;
            else if (income > 40000) percentage = 0.2;
            else if (income > 100000) percentage = 0.3;
            else if (income > 300000) percentage = 0.4;
            else if (income > 500000) percentage = 0.5;
            double amount = income * percentage / 100;
            percentageField.setText(String.valueOf(percentage));
            donationField.setText(String.format("%.2f", amount));
            if (percentage == 0.0) {
                JOptionPane.showMessageDialog(this,
                    "No contribution rate is set for this income range yet.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid monthly income.");
        }
    }

    private Donor getDonorFromFields() {
        return new Donor(idField.getText(), nameField.getText(), mobileField.getText(),
            emailField.getText(), professionField.getText(),
            Double.parseDouble(incomeField.getText()),
            Double.parseDouble(percentageField.getText()),
            Double.parseDouble(donationField.getText()));
    }

    private void addDonor() {
        try {
            if (idField.getText().isEmpty() || nameField.getText().isEmpty()
                    || mobileField.getText().isEmpty() || incomeField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in the required fields.");
                return;
            }
            if (percentageField.getText().isEmpty()) calculateDonation();
            if (percentageField.getText().isEmpty()) return;
            if (donorService.searchDonor(idField.getText()) != null) {
                JOptionPane.showMessageDialog(this, "This Donor ID already exists."); return;
            }
            donorService.addDonor(getDonorFromFields());
            showDonors(); clearFields();
            JOptionPane.showMessageDialog(this, "Donor added successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please check the income and calculate donation.");
        }
    }

    private void updateDonor() {
        try {
            if (donorService.searchDonor(idField.getText()) == null) {
                JOptionPane.showMessageDialog(this, "Donor not found."); return;
            }
            if (percentageField.getText().isEmpty()) calculateDonation();
            if (percentageField.getText().isEmpty()) return;
            donorService.updateDonor(idField.getText(), getDonorFromFields());
            showDonors(); clearFields();
            JOptionPane.showMessageDialog(this, "Donor updated successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid income and calculate donation.");
        }
    }

    private void deleteDonor() {
        String id = idField.getText();
        if (donorService.searchDonor(id) == null) {
            JOptionPane.showMessageDialog(this, "Donor not found."); return;
        }
        donorService.deleteDonor(id); showDonors(); clearFields();
        JOptionPane.showMessageDialog(this, "Donor deleted successfully.");
    }

    private void searchDonor() {
        Donor d = donorService.searchDonor(idField.getText());
        if (d == null) { JOptionPane.showMessageDialog(this, "Donor not found."); return; }
        nameField.setText(d.getName()); mobileField.setText(d.getMobileNumber());
        emailField.setText(d.getEmail()); professionField.setText(d.getProfession());
        incomeField.setText(String.valueOf(d.getMonthlyIncome()));
        percentageField.setText(String.valueOf(d.getContributionPercentage()));
        donationField.setText(String.valueOf(d.getDonationAmount()));
    }

    private void showDonors() {
        tableModel.setRowCount(0);
        ArrayList<Donor> list = donorService.getAllDonors();
        for (Donor d : list) {
            Object[] row = {d.getDonorId(), d.getName(), d.getMobileNumber(), d.getEmail(),
                d.getProfession(), d.getMonthlyIncome(), d.getContributionPercentage(),
                d.getDonationAmount()};
            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        idField.setText(""); nameField.setText(""); 
        mobileField.setText("");
        emailField.setText(""); professionField.setText(""); 
        incomeField.setText("");
        percentageField.setText(""); 
        donationField.setText("");
        donorTable.clearSelection();
    }
}
