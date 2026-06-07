package ui;

import javax.swing.*;
import dao.AppointmentDAO;
import model.Appointment;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppointmentForm extends JFrame {

    private JTextField txtAppointmentId;
    private JTextField txtAppointmentDate;

    private JComboBox<String> cmbPatient;
    private JComboBox<String> cmbDoctor;
    private JComboBox<String> cmbStatus;

    private JTable table;
    private DefaultTableModel model;
    private AppointmentDAO appointmentDAO =
            new AppointmentDAO();
    public AppointmentForm() {

        setTitle("Appointment Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // TITLE

        JLabel title = new JLabel(
                "APPOINTMENT MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000, 60));

        mainPanel.add(title, BorderLayout.NORTH);

        // FORM PANEL

        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 15, 15));

        formPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        formPanel.setBackground(bgColor);

        txtAppointmentId = new JTextField();

        txtAppointmentDate = new JTextField();

        cmbPatient = new JComboBox<>();
        cmbDoctor = new JComboBox<>();
        cmbStatus = new JComboBox<>();

        // Dummy Data

        cmbPatient.addItem("1 - John Smith");
        cmbPatient.addItem("2 - Sarah Johnson");

        cmbDoctor.addItem("1 - Dr Patel");
        cmbDoctor.addItem("2 - Dr Shah");

        cmbStatus.addItem("Scheduled");
        cmbStatus.addItem("Completed");
        cmbStatus.addItem("Cancelled");

        formPanel.add(new JLabel("Appointment ID"));
        formPanel.add(txtAppointmentId);

        formPanel.add(new JLabel("Patient"));
        formPanel.add(cmbPatient);

        formPanel.add(new JLabel("Doctor"));
        formPanel.add(cmbDoctor);

        formPanel.add(new JLabel("Appointment Date"));
        formPanel.add(txtAppointmentDate);

        formPanel.add(new JLabel("Status"));
        formPanel.add(cmbStatus);

        // BUTTON PANEL

        JPanel buttonPanel = new JPanel();

        JButton btnBook = new JButton("Book Appointment");
        JButton btnUpdate = new JButton("Update");
        JButton btnCancel = new JButton("Cancel");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnBook);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        // TABLE

        model = new DefaultTableModel();

        model.addColumn("Appointment ID");
        model.addColumn("Patient");
        model.addColumn("Doctor");
        model.addColumn("Appointment Date");
        model.addColumn("Status");

        table = new JTable(model);

        table.setRowHeight(25);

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

        // EVENTS

        btnBook.addActionListener(e -> {

            try {

                Appointment appointment =
                        new Appointment();

                int patientId =
                        Integer.parseInt(
                                cmbPatient
                                .getSelectedItem()
                                .toString()
                                .split(" - ")[0]);

                int doctorId =
                        Integer.parseInt(
                                cmbDoctor
                                .getSelectedItem()
                                .toString()
                                .split(" - ")[0]);

                appointment.setPatientId(patientId);

                appointment.setDoctorId(doctorId);

                appointment.setAppointmentDate(
                        txtAppointmentDate.getText());

                appointment.setStatus(
                        cmbStatus.getSelectedItem()
                                .toString());

                boolean success =
                        appointmentDAO
                        .addAppointment(appointment);

                if(success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment Saved");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Save Failed");
                }

            } catch(Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        });

        btnUpdate.addActionListener(e -> {

            try {

                Appointment appointment =
                        new Appointment();

                appointment.setAppointmentId(
                        Integer.parseInt(
                                txtAppointmentId.getText()));

                int patientId =
                        Integer.parseInt(
                                cmbPatient.getSelectedItem()
                                        .toString()
                                        .split(" - ")[0]);

                int doctorId =
                        Integer.parseInt(
                                cmbDoctor.getSelectedItem()
                                        .toString()
                                        .split(" - ")[0]);

                appointment.setPatientId(patientId);

                appointment.setDoctorId(doctorId);

                appointment.setAppointmentDate(
                        txtAppointmentDate.getText());

                appointment.setStatus(
                        cmbStatus.getSelectedItem()
                                .toString());

                boolean success =
                        appointmentDAO
                        .updateAppointment(
                                appointment);

                if(success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment Updated");

                    loadAppointments();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Update Failed");
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        btnCancel.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(
                                txtAppointmentId.getText());

                boolean success =
                        appointmentDAO
                        .cancelAppointment(id);

                if(success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment Cancelled");

                    loadAppointments();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Cancel Failed");
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
        });

        btnSearch.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(
                                txtAppointmentId.getText());

                Appointment appointment =
                        appointmentDAO
                        .searchAppointment(id);

                if(appointment != null) {

                    txtAppointmentDate.setText(
                            appointment
                            .getAppointmentDate());

                    cmbStatus.setSelectedItem(
                            appointment
                            .getStatus());

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment Found");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment Not Found");
                }

            } catch(Exception ex) {

                ex.printStackTrace();
            }
            
        });

        btnClear.addActionListener(e -> {

            txtAppointmentId.setText("");
            txtAppointmentDate.setText("");

            cmbPatient.setSelectedIndex(0);
            cmbDoctor.setSelectedIndex(0);
            cmbStatus.setSelectedIndex(0);

        });
        loadAppointments();
        setVisible(true);
    }
    private void loadAppointments() {

        model.setRowCount(0);

        for(Appointment appointment :
                appointmentDAO
                .getAllAppointments()) {

            model.addRow(new Object[] {

                    appointment.getAppointmentId(),

                    appointment.getPatientId(),

                    appointment.getDoctorId(),

                    appointment.getAppointmentDate(),

                    appointment.getStatus()

            });
        }
    }
}