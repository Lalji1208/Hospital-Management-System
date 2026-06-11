package ui;

import javax.swing.*;
import dao.AppointmentDAO;
import dao.DoctorDAO;
import dao.PatientDAO;
import model.Appointment;
import model.Doctor;
import model.Patient;

import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class AppointmentForm extends JFrame {
	
	

    private JTextField txtAppointmentId;
    private JSpinner appointmentDateSpinner;

    private JComboBox<String> cmbPatient;
    private JComboBox<String> cmbDoctor;
    private JComboBox<String> cmbStatus;
    
    private PatientDAO patientDAO = new PatientDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();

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
        txtAppointmentId.setEditable(false);

        SpinnerDateModel dateModel =
                new SpinnerDateModel();

        appointmentDateSpinner =
                new JSpinner(dateModel);

        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(
                        appointmentDateSpinner,
                        "yyyy-MM-dd HH:mm:ss");

        appointmentDateSpinner.setEditor(editor);

        cmbPatient = new JComboBox<>();
        cmbDoctor = new JComboBox<>();
        cmbStatus = new JComboBox<>();
        cmbStatus.setEnabled(false);

        // Dummy Data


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
        formPanel.add(appointmentDateSpinner);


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

        table.getSelectionModel()
        .addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0){

                txtAppointmentId.setText(
                        model.getValueAt(row,0)
                                .toString());
                try {

                    SimpleDateFormat sdf =
                            new SimpleDateFormat(
                                    "yyyy-MM-dd HH:mm:ss");

                    appointmentDateSpinner.setValue(
                            sdf.parse(
                                    model.getValueAt(row,3)
                                            .toString()));

                } catch(Exception ex) {

                    ex.printStackTrace();
                }

                cmbStatus.setSelectedItem(
                        model.getValueAt(row,4)
                                .toString());

                int patientId =
                        Integer.parseInt(
                                model.getValueAt(row,1)
                                        .toString());

                int doctorId =
                        Integer.parseInt(
                                model.getValueAt(row,2)
                                        .toString());

                for(int i=0;i<cmbPatient.getItemCount();i++){

                    if(cmbPatient.getItemAt(i)
                            .startsWith(
                            patientId + " -")){

                        cmbPatient.setSelectedIndex(i);
                        break;
                    }
                }

                for(int i=0;i<cmbDoctor.getItemCount();i++){

                    if(cmbDoctor.getItemAt(i)
                            .startsWith(
                            doctorId + " -")){

                        cmbDoctor.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });
        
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

                SimpleDateFormat sdf =
                        new SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss");

                appointment.setAppointmentDate(
                        sdf.format(
                                (Date) appointmentDateSpinner.getValue()));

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
                    loadAppointments();

                    clearFields();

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
                
                if(txtAppointmentId.getText().trim().isEmpty()){

                    JOptionPane.showMessageDialog(
                            this,
                            "Please select an appointment first");

                    return;
                }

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

                SimpleDateFormat sdf =
                        new SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss");

                appointment.setAppointmentDate(
                        sdf.format(
                                (Date) appointmentDateSpinner.getValue()));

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
                    clearFields();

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

            	if(txtAppointmentId.getText().trim().isEmpty()){

            	    JOptionPane.showMessageDialog(
            	            this,
            	            "Please select an appointment first");

            	    return;
            	}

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
                    clearFields();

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

            	if(txtAppointmentId.getText().trim().isEmpty()){

            	    JOptionPane.showMessageDialog(
            	            this,
            	            "Enter Appointment ID");

            	    return;
            	}
            	int id =
            	        Integer.parseInt(
            	                txtAppointmentId.getText());

                Appointment appointment =
                        appointmentDAO
                        .searchAppointment(id);

                if(appointment != null) {

                    for(int i=0;i<cmbPatient.getItemCount();i++){

                        if(cmbPatient.getItemAt(i)
                                .startsWith(
                                appointment.getPatientId()+" -")){

                            cmbPatient.setSelectedIndex(i);
                            break;
                        }
                    }

                    for(int i=0;i<cmbDoctor.getItemCount();i++){

                        if(cmbDoctor.getItemAt(i)
                                .startsWith(
                                appointment.getDoctorId()+" -")){

                            cmbDoctor.setSelectedIndex(i);
                            break;
                        }
                    }

                    try {

                        SimpleDateFormat sdf =
                                new SimpleDateFormat(
                                        "yyyy-MM-dd HH:mm:ss");

                        appointmentDateSpinner.setValue(
                                sdf.parse(
                                        appointment.getAppointmentDate()));

                    } catch(Exception ex) {

                        ex.printStackTrace();
                    }

                    cmbStatus.setSelectedItem(
                            appointment.getStatus());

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

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        });

        btnClear.addActionListener(e -> {

        	 clearFields();

        });
        loadPatients();
        loadDoctors();
        loadAppointments();
        setVisible(true);
    }
    
    private void clearFields(){

        txtAppointmentId.setText("");

        appointmentDateSpinner.setValue(
                new Date());

        if(cmbPatient.getItemCount()>0)
            cmbPatient.setSelectedIndex(0);

        if(cmbDoctor.getItemCount()>0)
            cmbDoctor.setSelectedIndex(0);

        cmbStatus.setSelectedIndex(0);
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
    
    private void loadPatients() {

        cmbPatient.removeAllItems();

        ArrayList<Patient> patients =
                patientDAO.getAllPatients();

        for(Patient p : patients) {

            cmbPatient.addItem(
                    p.getPatientId() +
                    " - " +
                    p.getFirstName() +
                    " " +
                    p.getLastName()
            );
        }
    }
    
    private void loadDoctors() {

        cmbDoctor.removeAllItems();

        ArrayList<Doctor> doctors =
                doctorDAO.getAllDoctors();

        for(Doctor d : doctors) {

            cmbDoctor.addItem(
                    d.getDoctorId() +
                    " - Dr " +
                    d.getLastName()
            );
        }
    }
}