package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Hospital Management System");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        

        Color primary = new Color(41, 128, 185);
        Color background = new Color(236, 240, 241);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(background);

        JLabel title = new JLabel(
                "HOSPITAL MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primary);
        title.setPreferredSize(new Dimension(1000, 80));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        centerPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        centerPanel.setBackground(background);

        JButton btnPatients = createButton("Patients");

        btnPatients.addActionListener(e -> {
            new PatientForm();
        });
        JButton btnDoctors = createButton("Doctors");
        btnDoctors.addActionListener(e -> {
            new DoctorForm();
        });
        JButton btnDepartments = createButton("Departments");
        btnDepartments.addActionListener(e ->
        new DepartmentForm());
        JButton btnAppointments = createButton("Appointments");
        btnAppointments.addActionListener(e ->
        new AppointmentForm());
        JButton btnBilling = createButton("Billing");
        btnBilling.addActionListener(e ->
        new BillingForm());
        
//        JButton btnReports = createButton("Reports");
//        btnReports.addActionListener(e ->
//        new ReportForm());
        
        
        
        
        JButton btnLogout = createButton("Logout");
        btnLogout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if(choice == JOptionPane.YES_OPTION){

                dispose();

                new LoginForm();
            }
        });
        centerPanel.add(btnPatients);
        centerPanel.add(btnDoctors);
        centerPanel.add(btnDepartments);
        centerPanel.add(btnAppointments);
        centerPanel.add(btnBilling);
        //centerPanel.add(btnReports);
        centerPanel.add(btnLogout);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
    
    

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setFocusPainted(false);

        return button;
    }
}