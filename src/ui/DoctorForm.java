package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import dao.DoctorDAO;
import model.Doctor;
import java.util.List;

public class DoctorForm extends JFrame {

    private JTextField txtDoctorId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtSpecialization;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JComboBox<String> cmbDepartment;
    private JTextField txtSearchDoctorId;
    

    
    private JTable table;
    private DefaultTableModel model;
    private DoctorDAO DoctorDAO =
            new DoctorDAO();

    public DoctorForm() {

        setTitle("Doctor Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        JLabel title = new JLabel("DOCTOR MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000, 60));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(
                new GridLayout(4,4,15,15));

        formPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        formPanel.setBackground(bgColor);

        txtDoctorId = new JTextField();
        txtDoctorId.setEditable(false);
        txtFirstName = new JTextField();
        txtSearchDoctorId = new JTextField(10);
        txtLastName = new JTextField();
        txtSpecialization = new JTextField();
        txtPhone = new JTextField();
        txtEmail = new JTextField();
        cmbDepartment = new JComboBox<>();

        cmbDepartment.addItem("1 - Cardiology");
        cmbDepartment.addItem("2 - Neurology");
        cmbDepartment.addItem("3 - Orthopedics");
        cmbDepartment.addItem("4 - Pediatrics");
        cmbDepartment.addItem("5 - General Medicine");

        formPanel.add(new JLabel("Doctor ID"));
        formPanel.add(txtDoctorId);

        formPanel.add(new JLabel("First Name"));
        formPanel.add(txtFirstName);

        formPanel.add(new JLabel("Last Name"));
        formPanel.add(txtLastName);

        formPanel.add(new JLabel("Specialization"));
        formPanel.add(txtSpecialization);

        formPanel.add(new JLabel("Phone"));
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Email"));
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Department"));
        formPanel.add(cmbDepartment);

        JPanel buttonPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        
        JPanel searchPanel = new JPanel();

        searchPanel.add(new JLabel("Search Doctor ID"));
        searchPanel.add(txtSearchDoctorId);
        searchPanel.add(btnSearch);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        model = new DefaultTableModel() {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        model.addColumn("Doctor ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Specialization");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Department");

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel centerPanel =
                new JPanel(new BorderLayout());

        JPanel topPanel =
                new JPanel(new BorderLayout());

        topPanel.add(searchPanel,
                BorderLayout.NORTH);
        
        topPanel.add(formPanel,
                BorderLayout.CENTER);

        topPanel.add(buttonPanel,
                BorderLayout.SOUTH);

        centerPanel.add(topPanel,
                BorderLayout.NORTH);

        centerPanel.add(scrollPane,
                BorderLayout.CENTER);

        mainPanel.add(centerPanel,
                BorderLayout.CENTER);

        add(mainPanel);

        btnAdd.addActionListener(e -> {

            Doctor doctor =
                    new Doctor();

            doctor.setFirstName(
                    txtFirstName.getText());

            doctor.setLastName(
                    txtLastName.getText());

            doctor.setSpecialization(
                    txtSpecialization.getText());

            doctor.setPhone(
                    txtPhone.getText());

            doctor.setEmail(
                    txtEmail.getText());

            String dept =
                    cmbDepartment.getSelectedItem().toString();

            int departmentId =
                    Integer.parseInt(
                            dept.split("-")[0].trim());

            doctor.setDepartmentId(departmentId);

            if(DoctorDAO.addDoctor(doctor)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Added Successfully");

                loadDoctors();
                clearFields();
            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed To Add Doctor");
            }

        });

        btnUpdate.addActionListener(e -> {
        	
        	if(txtDoctorId.getText().trim().isEmpty()){

        	    JOptionPane.showMessageDialog(
        	            this,
        	            "Search or select a doctor first");

        	    return;
        	}

            Doctor doctor =
                    new Doctor();
            
            doctor.setDoctorId(
                    Integer.parseInt(
                            txtDoctorId.getText()));

           
            doctor.setFirstName(
                    txtFirstName.getText());

            doctor.setLastName(
                    txtLastName.getText());

            doctor.setSpecialization(
                    txtSpecialization.getText());

            doctor.setPhone(
                    txtPhone.getText());

            doctor.setEmail(
                    txtEmail.getText());
            

            String dept =
                    cmbDepartment.getSelectedItem().toString();

            int departmentId =
                    Integer.parseInt(
                            dept.split("-")[0].trim());

            doctor.setDepartmentId(departmentId);
            

            if(DoctorDAO.updateDoctor(doctor)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Updated Successfully");
                

                loadDoctors();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed");
            }

        });

        btnDelete.addActionListener(e -> {
        	
        	if(txtDoctorId.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(
                        this,
                        "Search or select a doctor first");

                return;
            }
            

            int id =
                    Integer.parseInt(
                    		
                            txtDoctorId.getText());

            if(DoctorDAO.deleteDoctor(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Deleted");

                loadDoctors();
                clearFields();
            } 

        });
        
        
        
        btnSearch.addActionListener(e -> {

        	if(txtSearchDoctorId.getText().trim().isEmpty()){

        	    JOptionPane.showMessageDialog(
        	            this,
        	            "Enter Doctor ID");

        	    return;
        	}
        	int id =
        	        Integer.parseInt(
        	                txtSearchDoctorId.getText());

            Doctor doctor =
                    DoctorDAO.searchDoctor(id);

            if(doctor != null) {
            	
            	 txtDoctorId.setText(
                         String.valueOf(
                                 doctor.getDoctorId()));

                 txtDoctorId.setEditable(false);

                txtFirstName.setText(
                        doctor.getFirstName());

                txtLastName.setText(
                        doctor.getLastName());

                txtSpecialization.setText(
                        doctor.getSpecialization());

                txtPhone.setText(
                        doctor.getPhone());

                txtEmail.setText(
                        doctor.getEmail());

                for(int i=0; i<cmbDepartment.getItemCount(); i++){

                    String item =
                            cmbDepartment.getItemAt(i);

                    if(item.startsWith(
                            doctor.getDepartmentId() + " ")){

                        cmbDepartment.setSelectedIndex(i);
                        break;
                    }
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Not Found");
            }
            
           

        });

        btnClear.addActionListener(e -> clearFields());
        
       
        
        table.getSelectionModel()
        .addListSelectionListener(e -> {

       if(!e.getValueIsAdjusting()
               && table.getSelectedRow() != -1){

           int row = table.getSelectedRow();

           txtDoctorId.setText(
                   model.getValueAt(row,0).toString());
           txtDoctorId.setEditable(false);

           txtFirstName.setText(
                   model.getValueAt(row,1).toString());

           txtLastName.setText(
                   model.getValueAt(row,2).toString());

           txtSpecialization.setText(
                   model.getValueAt(row,3).toString());

           txtPhone.setText(
                   model.getValueAt(row,4).toString());

           txtEmail.setText(
                   model.getValueAt(row,5).toString());

           String departmentName =
        	        model.getValueAt(row,6).toString();

        	for(int i=0; i<cmbDepartment.getItemCount(); i++) {

        	    String item =
        	            cmbDepartment.getItemAt(i);

        	    if(item.contains(departmentName)) {

        	        cmbDepartment.setSelectedIndex(i);
        	        break;
        	    }
        	}

        	
       }
   });
        loadDoctors();
        setVisible(true);
    }
    private void loadDoctors() {

        model.setRowCount(0);

        List<Doctor> doctors =
                DoctorDAO.getAllDoctors();

        for(Doctor doctor : doctors) {

            model.addRow(new Object[] {

                    doctor.getDoctorId(),
                    doctor.getFirstName(),
                    doctor.getLastName(),
                    doctor.getSpecialization(),
                    doctor.getPhone(),
                    doctor.getEmail(),
                    getDepartmentName(doctor.getDepartmentId())

            });
        }
    }
    private void clearFields() {

        txtDoctorId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtSpecialization.setText("");
        txtPhone.setText("");
        txtEmail.setText("");

        cmbDepartment.setSelectedIndex(0);

        txtDoctorId.setEditable(false);
        
        txtSearchDoctorId.setText("");
        table.clearSelection();
    }
    
    private String getDepartmentName(int deptId) {

        switch(deptId) {

            case 1:
                return "Cardiology";

            case 2:
                return "Neurology";

            case 3:
                return "Orthopedics";

            case 4:
                return "Pediatrics";

            case 5:
                return "General Medicine";

            default:
                return "Unknown";
        }
    }
    
}