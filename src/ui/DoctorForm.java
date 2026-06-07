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
    private JTextField txtDepartmentId;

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
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtSpecialization = new JTextField();
        txtPhone = new JTextField();
        txtEmail = new JTextField();
        txtDepartmentId = new JTextField();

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

        formPanel.add(new JLabel("Department ID"));
        formPanel.add(txtDepartmentId);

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

        model = new DefaultTableModel();

        model.addColumn("Doctor ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Specialization");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Department ID");

        table = new JTable(model);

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

            doctor.setDepartmentId(
                    Integer.parseInt(
                            txtDepartmentId.getText()));

            if(DoctorDAO.addDoctor(doctor)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Added Successfully");

                loadDoctors();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed To Add Doctor");
            }

        });

        btnUpdate.addActionListener(e -> {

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

            doctor.setDepartmentId(
                    Integer.parseInt(
                            txtDepartmentId.getText()));

            if(DoctorDAO.updateDoctor(doctor)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Updated Successfully");

                loadDoctors();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed");
            }

        });

        btnDelete.addActionListener(e -> {

            int id =
                    Integer.parseInt(
                            txtDoctorId.getText());

            if(DoctorDAO.deleteDoctor(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Deleted");

                loadDoctors();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete Failed");
            }

        });
        btnSearch.addActionListener(e -> {

            int id =
                    Integer.parseInt(
                            txtDoctorId.getText());

            Doctor doctor =
                    DoctorDAO.searchDoctor(id);

            if(doctor != null) {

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

                txtDepartmentId.setText(
                        String.valueOf(
                                doctor.getDepartmentId()));

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Doctor Not Found");
            }

        });

        btnClear.addActionListener(e -> {

            txtDoctorId.setText("");
            txtFirstName.setText("");
            txtLastName.setText("");
            txtSpecialization.setText("");
            txtPhone.setText("");
            txtEmail.setText("");
            txtDepartmentId.setText("");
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
                    doctor.getDepartmentId()

            });
        }
    }
    
}