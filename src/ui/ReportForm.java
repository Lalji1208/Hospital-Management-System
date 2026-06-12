package ui;

import javax.swing.*;
import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private Connection conn =
            DatabaseConnection.getConnection();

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

            try {

                model.setRowCount(0);
                model.setColumnCount(0);

                model.addColumn("Patient ID");
                model.addColumn("Patient Name");
                model.addColumn("Appointment Date");
                model.addColumn("Status");

                String sql =
                        "SELECT p.PatientID, p.FirstName, " +
                        "a.AppointmentDate, a.Status " +
                        "FROM patients p " +
                        "JOIN appointments a " +
                        "ON p.PatientID = a.PatientID";

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql);

                while(rs.next()) {

                    model.addRow(new Object[] {

                            rs.getInt("PatientID"),
                            rs.getString("FirstName"),
                            rs.getString("AppointmentDate"),
                            rs.getString("Status")

                    });
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        btnDoctorsDepartment.addActionListener(e -> {

            try {

                model.setRowCount(0);
                model.setColumnCount(0);

                model.addColumn("Doctor ID");
                model.addColumn("Doctor Name");
                model.addColumn("Department");

                String sql =
                        "SELECT d.DoctorID, d.FirstName, " +
                        "dep.DepartmentName " +
                        "FROM doctors d " +
                        "JOIN departments dep " +
                        "ON d.DepartmentID = dep.DepartmentID";

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql);

                while(rs.next()) {

                    model.addRow(new Object[] {

                            rs.getInt("DoctorID"),
                            rs.getString("FirstName"),
                            rs.getString("DepartmentName")

                    });
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        btnBillingDetails.addActionListener(e -> {

            try {

                model.setRowCount(0);
                model.setColumnCount(0);

                model.addColumn("Patient");
                model.addColumn("Amount");
                model.addColumn("Payment Status");

                String sql =
                        "SELECT p.FirstName, " +
                        "b.Amount, b.PaymentStatus " +
                        "FROM patients p " +
                        "JOIN appointments a " +
                        "ON p.PatientID = a.PatientID " +
                        "JOIN bills b " +
                        "ON a.AppointmentID = b.AppointmentID";

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql);

                while(rs.next()) {

                    model.addRow(new Object[] {

                            rs.getString("FirstName"),
                            rs.getDouble("Amount"),
                            rs.getString("PaymentStatus")

                    });
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        btnDailySchedule.addActionListener(e -> {

            try {

                model.setRowCount(0);
                model.setColumnCount(0);

                model.addColumn("Appointment ID");
                model.addColumn("Patient");
                model.addColumn("Doctor");
                model.addColumn("Date");
                model.addColumn("Status");

                String sql =
                        "SELECT a.AppointmentID, " +
                        "CONCAT(p.FirstName,' ',p.LastName) AS PatientName, " +
                        "CONCAT(d.FirstName,' ',d.LastName) AS DoctorName, " +
                        "a.AppointmentDate, " +
                        "a.Status " +
                        "FROM appointments a " +
                        "JOIN patients p " +
                        "ON a.PatientID = p.PatientID " +
                        "JOIN doctors d " +
                        "ON a.DoctorID = d.DoctorID";

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql);

                while(rs.next()) {

                    model.addRow(new Object[] {

                    		rs.getInt("AppointmentID"),
                    	    rs.getString("PatientName"),
                    	    rs.getString("DoctorName"),
                    	    rs.getString("AppointmentDate"),
                    	    rs.getString("Status")

                    });
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}