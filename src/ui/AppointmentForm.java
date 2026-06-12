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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.github.lgooddatepicker.components.DateTimePicker;

public class AppointmentForm extends JFrame {
	
	

   // private JTextField txtAppointmentId;
	
    private DateTimePicker appointmentDateTimePicker;
    
    private JComboBox<String> cmbPatient;
    private JComboBox<String> cmbDoctor;
    private JComboBox<String> cmbStatus;
    private JTextField txtSearchAppointmentId;
    
    private PatientDAO patientDAO = new PatientDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();

    private JTable table;
    private DefaultTableModel model;
    
    private JButton btnUpdate;
    private JButton btnCancel;
    
    private AppointmentDAO appointmentDAO =
            new AppointmentDAO();
   
    private int selectedAppointmentId = -1;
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


        appointmentDateTimePicker =
                new DateTimePicker();
        
        appointmentDateTimePicker
        .setDateTimeStrict(
                LocalDateTime.now());


        cmbPatient = new JComboBox<>();
        cmbDoctor = new JComboBox<>();
        cmbStatus = new JComboBox<>();
        cmbStatus.setEnabled(false);
        txtSearchAppointmentId =
                new JTextField(10);

        // Dummy Data


        cmbStatus.addItem("Scheduled");
        cmbStatus.addItem("Completed");
        cmbStatus.addItem("Cancelled");

       

        formPanel.add(new JLabel("Patient"));
        formPanel.add(cmbPatient);

        formPanel.add(new JLabel("Doctor"));
        formPanel.add(cmbDoctor);

        formPanel.add(new JLabel("Appointment Date & Time"));
        formPanel.add(appointmentDateTimePicker);


        // BUTTON PANEL

        JPanel buttonPanel = new JPanel();

        JButton btnBook = new JButton("Book Appointment");
        btnUpdate = new JButton("Update");
        btnCancel = new JButton("Cancel");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        
        btnUpdate.setEnabled(false);
        btnCancel.setEnabled(false);

        buttonPanel.add(btnBook);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnClear);
        
        JPanel searchPanel = new JPanel();

        searchPanel.add(
                new JLabel(
                        "Search Appointment ID"));

        searchPanel.add(
                txtSearchAppointmentId);

        searchPanel.add(
                btnSearch);

        // TABLE

        model =
                new DefaultTableModel(){

            @Override
            public boolean isCellEditable(
                    int row,
                    int column){

                return false;
            }
        };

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
            	
            	
            	
            	btnUpdate.setEnabled(true);
            	btnCancel.setEnabled(true);
            	
            	selectedAppointmentId =
            	        Integer.parseInt(
            	                model.getValueAt(row,0)
            	                        .toString());
            	
            	txtSearchAppointmentId.setText(
            	        String.valueOf(selectedAppointmentId));
            	
                try {

                    appointmentDateTimePicker
                            .setDateTimeStrict(

                            LocalDateTime.parse(

                                    model.getValueAt(row,3)
                                            .toString()
                                            .replace(" ", "T")
                            )
                    );

                } catch(Exception ex) {

                    ex.printStackTrace();
                } 

                cmbStatus.setSelectedItem(
                        model.getValueAt(row,4)
                                .toString());

                int appointmentId =
                        Integer.parseInt(
                                model.getValueAt(row,0)
                                        .toString());

                Appointment appointment =
                        appointmentDAO.searchAppointment(
                                appointmentId);

                if(appointment != null){

                    for(int i=0;i<cmbPatient.getItemCount();i++){

                        if(cmbPatient.getItemAt(i)
                                .startsWith(
                                appointment.getPatientId() + " -")){

                            cmbPatient.setSelectedIndex(i);
                            break;
                        }
                    }

                    for(int i=0;i<cmbDoctor.getItemCount();i++){

                        if(cmbDoctor.getItemAt(i)
                                .startsWith(
                                appointment.getDoctorId() + " -")){

                            cmbDoctor.setSelectedIndex(i);
                            break;
                        }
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

        JPanel controlPanel =
                new JPanel(
                        new BorderLayout());

        controlPanel.add(
                buttonPanel,
                BorderLayout.NORTH);

        controlPanel.add(
                searchPanel,
                BorderLayout.SOUTH);

        topPanel.add(
                controlPanel,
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

                if(appointmentDateTimePicker
                        .getDateTimeStrict() == null){

                    JOptionPane.showMessageDialog(
                            this,
                            "Please select appointment date and time");

                    return;
                }

                appointment.setAppointmentDate(

                        appointmentDateTimePicker
                                .getDateTimeStrict()
                                .format(
                                        DateTimeFormatter
                                        .ofPattern(
                                        "yyyy-MM-dd HH:mm:ss"))
                );
                
                
                LocalDateTime selectedDateTime =
                        appointmentDateTimePicker
                                .getDateTimeStrict();

                LocalDateTime currentDateTime =
                        LocalDateTime.now()
                                .plusMinutes(1);
                
                if(selectedDateTime.isBefore(currentDateTime)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment date cannot be in the past");
                    
                 
                    return;
                }
                
               
                
                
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
                
                if(selectedAppointmentId == -1){

                    JOptionPane.showMessageDialog(
                            this,
                            "Please select an appointment first");

                    return;
                }

                appointment.setAppointmentId(
                        selectedAppointmentId);
                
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

                if(appointmentDateTimePicker
                        .getDateTimeStrict() == null){

                    JOptionPane.showMessageDialog(
                            this,
                            "Please select appointment date and time");

                    return;
                }

                appointment.setAppointmentDate(

                        appointmentDateTimePicker
                                .getDateTimeStrict()
                                .format(
                                        DateTimeFormatter
                                        .ofPattern(
                                        "yyyy-MM-dd HH:mm:ss"))
                );
                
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

            	if(selectedAppointmentId == -1){

            	    JOptionPane.showMessageDialog(
            	            this,
            	            "Please select an appointment first");

            	    return;
            	}

            	int id = selectedAppointmentId;
            	
            	int option =
            	        JOptionPane.showConfirmDialog(
            	                this,
            	                "Are you sure you want to cancel this appointment?",
            	                "Confirm Cancellation",
            	                JOptionPane.YES_NO_OPTION);

            	if(option != JOptionPane.YES_OPTION){
            	    return;
            	}
            	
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

            	if(txtSearchAppointmentId
            	        .getText()
            	        .trim()
            	        .isEmpty()){

            	    JOptionPane.showMessageDialog(
            	            this,
            	            "Enter Appointment ID");

            	    return;
            	}
            	
            	int id =
            	        Integer.parseInt(
            	        		txtSearchAppointmentId.getText());
            	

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

                    	appointmentDateTimePicker
                        .setDateTimeStrict(

                        LocalDateTime.parse(

                                appointment
                                .getAppointmentDate()
                                .replace(" ", "T")
                        )
                );

                    } catch(Exception ex) {

                        ex.printStackTrace();
                    }

                    cmbStatus.setSelectedItem(
                            appointment.getStatus());
                    
                    selectedAppointmentId =
                            appointment.getAppointmentId();
                    
                    btnUpdate.setEnabled(true);
                    btnCancel.setEnabled(true);
                    
                    //below code jump to found search record
                    
                    for(int row = 0; row < table.getRowCount(); row++){

                        int tableAppointmentId =
                                Integer.parseInt(
                                        table.getValueAt(row, 0)
                                             .toString());

                        if(tableAppointmentId ==
                                appointment.getAppointmentId()){

                            table.setRowSelectionInterval(
                                    row,
                                    row);

                            table.scrollRectToVisible(
                                    table.getCellRect(
                                            row,
                                            0,
                                            true));

                            break;
                        }
                    }

                    JOptionPane.showMessageDialog(
                            this,
                            "Appointment "
                            + appointment.getAppointmentId()
                            + " found and highlighted in the table.");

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

    	selectedAppointmentId = -1;
    	
    	txtSearchAppointmentId.setText("");
    	
    	table.clearSelection();
    	btnUpdate.setEnabled(false);
    	btnCancel.setEnabled(false);

        appointmentDateTimePicker
        .setDateTimeStrict(
                LocalDateTime.now());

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

                    appointment.getPatientName(),
                    
                    appointment.getDoctorName(),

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