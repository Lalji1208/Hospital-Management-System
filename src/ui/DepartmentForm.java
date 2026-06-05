package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DepartmentForm extends JFrame {

    private JTextField txtDepartmentId;
    private JTextField txtDepartmentName;
    private JTextField txtLocation;

    private JTable table;
    private DefaultTableModel model;

    public DepartmentForm() {

        setTitle("Department Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // TITLE
        JLabel title = new JLabel(
                "DEPARTMENT MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000, 60));

        mainPanel.add(title, BorderLayout.NORTH);

        // FORM
        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 15, 15));

        formPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        formPanel.setBackground(bgColor);

        txtDepartmentId = new JTextField();
        txtDepartmentName = new JTextField();
        txtLocation = new JTextField();

        formPanel.add(new JLabel("Department ID"));
        formPanel.add(txtDepartmentId);

        formPanel.add(new JLabel("Department Name"));
        formPanel.add(txtDepartmentName);

        formPanel.add(new JLabel("Location"));
        formPanel.add(txtLocation);

        // BUTTONS
        JPanel buttonPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        // TABLE
        model = new DefaultTableModel();

        model.addColumn("Department ID");
        model.addColumn("Department Name");
        model.addColumn("Location");

        table = new JTable(model);

        table.setRowHeight(25);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel centerPanel =
                new JPanel(new BorderLayout());

        centerPanel.add(formPanel,
                BorderLayout.NORTH);

        centerPanel.add(buttonPanel,
                BorderLayout.CENTER);

        centerPanel.add(scrollPane,
                BorderLayout.SOUTH);

        mainPanel.add(centerPanel,
                BorderLayout.CENTER);

        add(mainPanel);

        // BUTTON EVENTS

        btnAdd.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Add Department Function"));

        btnUpdate.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Update Department Function"));

        btnDelete.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Delete Department Function"));

        btnSearch.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Search Department Function"));

        btnClear.addActionListener(e -> {

            txtDepartmentId.setText("");
            txtDepartmentName.setText("");
            txtLocation.setText("");

        });

        setVisible(true);
    }
}