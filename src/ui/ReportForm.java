package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ReportForm() {

        setTitle("Reports");
        setSize(1200,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41,128,185);

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "REPORTS",
                SwingConstants.CENTER);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        28));

        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(
                new Dimension(1000,60));

        mainPanel.add(title,
                BorderLayout.NORTH);

        JPanel reportPanel =
                new JPanel();

        reportPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        JButton btnPatientAppointments =
                new JButton("Patient Appointment Details");

        JButton btnDoctorsDepartment =
                new JButton("Doctors By Department");

        JButton btnBillingDetails =
                new JButton("Patient Billing Details");

        JButton btnDailySchedule =
                new JButton("Daily Appointment Schedule");

        reportPanel.add(btnPatientAppointments);
        reportPanel.add(btnDoctorsDepartment);
        reportPanel.add(btnBillingDetails);
        reportPanel.add(btnDailySchedule);

        mainPanel.add(reportPanel,
                BorderLayout.CENTER);

        model = new DefaultTableModel();

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        mainPanel.add(scrollPane,
                BorderLayout.SOUTH);

        add(mainPanel);

        // REPORT BUTTONS

        btnPatientAppointments.addActionListener(e -> {

            model.setRowCount(0);
            model.setColumnCount(0);

            model.addColumn("Patient ID");
            model.addColumn("Patient Name");
            model.addColumn("Appointment Date");

        });

        btnDoctorsDepartment.addActionListener(e -> {

            model.setRowCount(0);
            model.setColumnCount(0);

            model.addColumn("Doctor ID");
            model.addColumn("Doctor Name");
            model.addColumn("Department");

        });

        btnBillingDetails.addActionListener(e -> {

            model.setRowCount(0);
            model.setColumnCount(0);

            model.addColumn("Bill ID");
            model.addColumn("Patient");
            model.addColumn("Amount");
            model.addColumn("Status");

        });

        btnDailySchedule.addActionListener(e -> {

            model.setRowCount(0);
            model.setColumnCount(0);

            model.addColumn("Appointment ID");
            model.addColumn("Patient");
            model.addColumn("Doctor");
            model.addColumn("Date");

        });

        setVisible(true);
    }
}