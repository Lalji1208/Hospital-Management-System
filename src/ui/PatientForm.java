package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import dao.PatientDAO;
import model.Patient;
import java.util.List;


public class PatientForm extends JFrame {

    private JTextField txtPatientId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtGender;
    private JTextField txtDOB;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtAddress;
    private JTextField txtSearchPatientId;

    private JTable table;
    private DefaultTableModel model;
    private PatientDAO patientDAO =
            new PatientDAO();
    
    public PatientForm() {

        setTitle("Patient Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // ===== TITLE =====
        JLabel title = new JLabel("PATIENT MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000, 60));

        mainPanel.add(title, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(4, 4, 15, 15));
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(bgColor);

        txtPatientId = new JTextField();
        txtPatientId.setEditable(false);
        txtFirstName = new JTextField();
        txtSearchPatientId = new JTextField(10);
        txtLastName = new JTextField();
        txtGender = new JTextField();
        txtDOB = new JTextField();
        txtPhone = new JTextField();
        txtEmail = new JTextField();
        txtAddress = new JTextField();

        formPanel.add(new JLabel("Patient ID"));
        formPanel.add(txtPatientId);

        formPanel.add(new JLabel("First Name"));
        formPanel.add(txtFirstName);

        formPanel.add(new JLabel("Last Name"));
        formPanel.add(txtLastName);

        formPanel.add(new JLabel("Gender"));
        formPanel.add(txtGender);

        formPanel.add(new JLabel("Date Of Birth"));
        formPanel.add(txtDOB);

        formPanel.add(new JLabel("Phone"));
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Email"));
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Address"));
        formPanel.add(txtAddress);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bgColor);

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        
        JPanel searchPanel = new JPanel();

        searchPanel.add(
                new JLabel("Search Patient ID"));

        searchPanel.add(
                txtSearchPatientId);

        searchPanel.add(
                btnSearch);

        JButton[] buttons = {
                btnAdd,
                btnUpdate,
                btnDelete,
                btnClear
        };

        for (JButton btn : buttons) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        // ===== TABLE =====
        model = new DefaultTableModel(){

            @Override
            public boolean isCellEditable(
                    int row,
                    int column){

                return false;
            }
        };
        model.addColumn("Patient ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Gender");
        model.addColumn("DOB");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Address");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);

        // ===== CENTER =====
        JPanel centerPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());
        
        

        topPanel.add(formPanel, BorderLayout.CENTER);

        JPanel southPanel =
                new JPanel(new BorderLayout());

        southPanel.add(buttonPanel,
                BorderLayout.NORTH);

        southPanel.add(searchPanel,
                BorderLayout.SOUTH);

        topPanel.add(southPanel,
                BorderLayout.SOUTH);

        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // ===== BUTTON ACTIONS =====
        btnAdd.addActionListener(e -> {

            Patient patient =
                    new Patient();

            patient.setFirstName(
                    txtFirstName.getText());

            patient.setLastName(
                    txtLastName.getText());

            patient.setGender(
                    txtGender.getText());

            patient.setDateOfBirth(
                    txtDOB.getText());

            patient.setPhone(
                    txtPhone.getText());

            patient.setEmail(
                    txtEmail.getText());

            patient.setAddress(
                    txtAddress.getText());

            if(patientDAO.addPatient(patient)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Added Successfully");

                loadPatients();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed To Add Patient");
            }
        });
        
        btnUpdate.addActionListener(e -> {
        	
        	if(txtPatientId.getText().trim().isEmpty()){

        	    JOptionPane.showMessageDialog(
        	            this,
        	            "Search or select a patient first");

        	    return;
        	}

            Patient patient =
                    new Patient();

            patient.setPatientId(
                    Integer.parseInt(
                            txtPatientId.getText()));

            patient.setFirstName(
                    txtFirstName.getText());

            patient.setLastName(
                    txtLastName.getText());

            patient.setGender(
                    txtGender.getText());

            patient.setDateOfBirth(
                    txtDOB.getText());

            patient.setPhone(
                    txtPhone.getText());

            patient.setEmail(
                    txtEmail.getText());

            patient.setAddress(
                    txtAddress.getText());

            if(patientDAO.updatePatient(patient)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Updated Successfully");

                loadPatients();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed");
            }
        });
        

        btnDelete.addActionListener(e -> {

        	  if(txtPatientId.getText().trim().isEmpty()) {

        	        JOptionPane.showMessageDialog(
        	                this,
        	                "Search or select a patient first");

        	        return;
        	    }

        	    int id =
        	            Integer.parseInt(
        	                    txtPatientId.getText());

            if(patientDAO.deletePatient(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Deleted");

                loadPatients();
                clearFields();

            } 
        });

        btnSearch.addActionListener(e -> {

        	if(txtSearchPatientId.getText().trim().isEmpty()){

        	    JOptionPane.showMessageDialog(
        	            this,
        	            "Enter Patient ID");

        	    return;
        	}

        	int id =
        	        Integer.parseInt(
        	                txtSearchPatientId.getText());

            Patient patient =
                    patientDAO.searchPatientProcedure(id);

            
            if(patient != null) {
            	
            	 txtPatientId.setText(
            	            String.valueOf(
            	                    patient.getPatientId()));

                txtFirstName.setText(
                        patient.getFirstName());

                txtLastName.setText(
                        patient.getLastName());

                txtGender.setText(
                        patient.getGender());

                txtDOB.setText(
                        patient.getDateOfBirth());

                txtPhone.setText(
                        patient.getPhone());

                txtEmail.setText(
                        patient.getEmail());

                txtAddress.setText(
                        patient.getAddress());
                
                for(int i = 0; i < table.getRowCount(); i++){

                    if(Integer.parseInt(
                            model.getValueAt(i,0).toString())
                            == patient.getPatientId()){

                        table.setRowSelectionInterval(i, i);

                        table.scrollRectToVisible(
                                table.getCellRect(i, 0, true));

                        break;
                    }
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Not Found");
            }
        });

        btnClear.addActionListener(e -> clearFields());
        
        loadPatients();
        
        table.getSelectionModel()
        .addListSelectionListener(e -> {

       if(!e.getValueIsAdjusting()
               && table.getSelectedRow() != -1){

           int row = table.getSelectedRow();

           txtPatientId.setText(
                   model.getValueAt(row,0).toString());

           txtFirstName.setText(
                   model.getValueAt(row,1).toString());

           txtLastName.setText(
                   model.getValueAt(row,2).toString());

           txtGender.setText(
                   model.getValueAt(row,3).toString());

           txtDOB.setText(
                   model.getValueAt(row,4).toString());

           txtPhone.setText(
                   model.getValueAt(row,5).toString());

           txtEmail.setText(
                   model.getValueAt(row,6).toString());

           txtAddress.setText(
                   model.getValueAt(row,7).toString());
       }
   });
       
        setVisible(true);
    }
    private void loadPatients() {

        model.setRowCount(0);

        List<Patient> patients =
                patientDAO.getAllPatients();

        for(Patient patient : patients) {

            model.addRow(new Object[] {

                    patient.getPatientId(),
                    patient.getFirstName(),
                    patient.getLastName(),
                    patient.getGender(),
                    patient.getDateOfBirth(),
                    patient.getPhone(),
                    patient.getEmail(),
                    patient.getAddress()

            });
        }
    }
    private void clearFields() {

        txtPatientId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtGender.setText("");
        txtDOB.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        txtSearchPatientId.setText("");
        table.clearSelection();
        txtPatientId.setEditable(false);
    }
    
}