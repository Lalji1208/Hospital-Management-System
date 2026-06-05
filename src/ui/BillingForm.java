package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BillingForm extends JFrame {

    private JTextField txtBillId;
    private JTextField txtAppointmentId;
    private JTextField txtAmount;
    private JTextField txtBillDate;

    private JComboBox<String> cmbPaymentStatus;

    private JTable table;
    private DefaultTableModel model;

    public BillingForm() {

        setTitle("Billing Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "BILLING MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000,60));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel =
                new JPanel(new GridLayout(0,2,15,15));

        formPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        formPanel.setBackground(bgColor);

        txtBillId = new JTextField();
        txtAppointmentId = new JTextField();
        txtAmount = new JTextField();
        txtBillDate = new JTextField();

        cmbPaymentStatus = new JComboBox<>();

        cmbPaymentStatus.addItem("Pending");
        cmbPaymentStatus.addItem("Paid");

        formPanel.add(new JLabel("Bill ID"));
        formPanel.add(txtBillId);

        formPanel.add(new JLabel("Appointment ID"));
        formPanel.add(txtAppointmentId);

        formPanel.add(new JLabel("Amount"));
        formPanel.add(txtAmount);

        formPanel.add(new JLabel("Payment Status"));
        formPanel.add(cmbPaymentStatus);

        formPanel.add(new JLabel("Bill Date"));
        formPanel.add(txtBillDate);

        JPanel buttonPanel = new JPanel();

        JButton btnGenerate =
                new JButton("Generate Bill");

        JButton btnUpdate =
                new JButton("Update Payment");

        JButton btnSearch =
                new JButton("Search");

        JButton btnClear =
                new JButton("Clear");

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        model = new DefaultTableModel();

        model.addColumn("Bill ID");
        model.addColumn("Appointment ID");
        model.addColumn("Amount");
        model.addColumn("Payment Status");
        model.addColumn("Bill Date");

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(formPanel,
                BorderLayout.CENTER);

        topPanel.add(buttonPanel,
                BorderLayout.SOUTH);

        mainPanel.add(topPanel,
                BorderLayout.NORTH);

        mainPanel.add(scrollPane,
                BorderLayout.CENTER);

        add(mainPanel);

        btnGenerate.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Generate Bill"));

        btnUpdate.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Update Payment Status"));

        btnSearch.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Search Bill"));

        btnClear.addActionListener(e -> {

            txtBillId.setText("");
            txtAppointmentId.setText("");
            txtAmount.setText("");
            txtBillDate.setText("");

            cmbPaymentStatus.setSelectedIndex(0);

        });

        setVisible(true);
    }
}