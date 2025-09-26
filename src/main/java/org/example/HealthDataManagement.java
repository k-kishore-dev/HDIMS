package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class HealthDataManagement extends JFrame {
    private JTextField nameField, ageField, issueField;
    private JComboBox<String> genderBox;
    private DefaultTableModel tableModel;
    private JTable table;
    private static final String FILE_NAME = "patients.csv";

    public HealthDataManagement() {
        setTitle("Health Data Management System (CSV)");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🎨 Main Colors
        Color bgColor = new Color(240, 248, 255);   // light blue background
        Color panelColor = new Color(70, 130, 180); // steel blue panel
        Color buttonColor = new Color(100, 149, 237); // cornflower blue
        Color tableHeaderColor = new Color(65, 105, 225); // royal blue
        Color tableRowColor = new Color(224, 255, 255); // light cyan

        // Input Panel (top)
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(panelColor);

        JLabel titleLabel = new JLabel("Patient Information Form", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);

        inputPanel.add(new JLabel("Name:", JLabel.RIGHT)).setForeground(Color.WHITE);
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:", JLabel.RIGHT)).setForeground(Color.WHITE);
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Gender:", JLabel.RIGHT)).setForeground(Color.WHITE);
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        inputPanel.add(genderBox);

        inputPanel.add(new JLabel("Health Issue:", JLabel.RIGHT)).setForeground(Color.WHITE);
        issueField = new JTextField();
        inputPanel.add(issueField);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(bgColor);

        JButton addButton = new JButton("➕ Add Record");
        JButton deleteButton = new JButton("🗑 Delete Record");
        JButton saveButton = new JButton("💾 Save to CSV");
        JButton loadButton = new JButton("📂 Load from CSV");

        JButton[] buttons = {addButton, deleteButton, saveButton, loadButton};
        for (JButton btn : buttons) {
            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(160, 35));
            buttonPanel.add(btn);
        }

        // Table
        String[] columnNames = {"Name", "Age", "Gender", "Health Issue"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setBackground(tableRowColor);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTableHeader header = table.getTableHeader();
        header.setBackground(tableHeaderColor);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane tableScroll = new JScrollPane(table);

        // Add record
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String age = ageField.getText().trim();
                String gender = genderBox.getSelectedItem().toString();
                String issue = issueField.getText().trim();

                if (name.isEmpty() || age.isEmpty() || issue.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Fill all fields!");
                    return;
                }

                tableModel.addRow(new Object[]{name, age, gender, issue});
                JOptionPane.showMessageDialog(this, "Record Added Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // Delete record
        deleteButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tableModel.removeRow(row);
                JOptionPane.showMessageDialog(this, "Record Deleted!");
            } else {
                JOptionPane.showMessageDialog(this, "Select a record to delete!");
            }
        });

        // Save records to CSV
        saveButton.addActionListener(e -> saveToCSV());

        // Load records from CSV
        loadButton.addActionListener(e -> loadFromCSV());

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(titleLabel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.WEST);
        add(buttonPanel, BorderLayout.SOUTH);
        add(tableScroll, BorderLayout.CENTER);

        getContentPane().setBackground(bgColor);
    }

    // Save table data to CSV file
    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    pw.print(tableModel.getValueAt(i, j));
                    if (j < tableModel.getColumnCount() - 1) pw.print(",");
                }
                pw.println();
            }
            JOptionPane.showMessageDialog(this, "Data saved to " + FILE_NAME);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    // Load data from CSV file
    private void loadFromCSV() {
        tableModel.setRowCount(0); // Clear current data
        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");
                tableModel.addRow(data);
            }
            JOptionPane.showMessageDialog(this, "Data loaded from " + FILE_NAME);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "No file found! Add records and save first.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HealthDataManagement().setVisible(true);
        });
    }
}
