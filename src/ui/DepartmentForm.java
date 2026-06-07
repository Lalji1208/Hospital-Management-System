package ui;

import dao.DepartmentDAO;
import model.Department;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DepartmentForm extends JFrame {

    private JTextField txtDepartmentId;
    private JTextField txtDepartmentName;
    private JTextField txtLocation;

    private JTable table;
    private DefaultTableModel model;

    private DepartmentDAO departmentDAO =
            new DepartmentDAO();

    public DepartmentForm() {

        setTitle("Department Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor =
                new Color(41, 128, 185);

        Color bgColor =
                new Color(245, 245, 245);

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(bgColor);

        // TITLE

        JLabel title = new JLabel(
                "DEPARTMENT MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        28));

        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(
                new Dimension(1000, 60));

        mainPanel.add(title,
                BorderLayout.NORTH);

        // FORM PANEL

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                0,2,15,15));

        formPanel.setBorder(
                new EmptyBorder(
                        20,20,20,20));

        formPanel.setBackground(bgColor);

        txtDepartmentId =
                new JTextField();

        txtDepartmentName =
                new JTextField();

        txtLocation =
                new JTextField();

        formPanel.add(
                new JLabel("Department ID"));

        formPanel.add(
                txtDepartmentId);

        formPanel.add(
                new JLabel("Department Name"));

        formPanel.add(
                txtDepartmentName);

        formPanel.add(
                new JLabel("Location"));

        formPanel.add(
                txtLocation);

        // BUTTONS

        JPanel buttonPanel =
                new JPanel();

        JButton btnAdd =
                new JButton("Add");

        JButton btnUpdate =
                new JButton("Update");

        JButton btnDelete =
                new JButton("Delete");

        JButton btnSearch =
                new JButton("Search");

        JButton btnClear =
                new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        // TABLE

        model =
                new DefaultTableModel();

        model.addColumn(
                "Department ID");

        model.addColumn(
                "Department Name");

        model.addColumn(
                "Location");

        table =
                new JTable(model);

        table.setRowHeight(25);

        JScrollPane scrollPane =
                new JScrollPane(table);

        // IMPROVED LAYOUT

        JPanel topPanel =
                new JPanel(
                        new BorderLayout());

        topPanel.add(
                formPanel,
                BorderLayout.CENTER);

        topPanel.add(
                buttonPanel,
                BorderLayout.SOUTH);

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER);

        add(mainPanel);

        // ADD

        btnAdd.addActionListener(e -> {

            Department department =
                    new Department();

            department.setDepartmentName(
                    txtDepartmentName.getText());

            department.setLocation(
                    txtLocation.getText());

            if(departmentDAO.addDepartment(
                    department)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department Added Successfully");

                loadDepartments();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed To Add Department");
            }
        });

        // UPDATE

        btnUpdate.addActionListener(e -> {

            Department department =
                    new Department();

            department.setDepartmentId(
                    Integer.parseInt(
                            txtDepartmentId.getText()));

            department.setDepartmentName(
                    txtDepartmentName.getText());

            department.setLocation(
                    txtLocation.getText());

            if(departmentDAO.updateDepartment(
                    department)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department Updated");

                loadDepartments();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed");
            }
        });

        // DELETE

        btnDelete.addActionListener(e -> {

            int id =
                    Integer.parseInt(
                            txtDepartmentId.getText());

            if(departmentDAO.deleteDepartment(
                    id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department Deleted");

                loadDepartments();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete Failed");
            }
        });

        // SEARCH

        btnSearch.addActionListener(e -> {

            int id =
                    Integer.parseInt(
                            txtDepartmentId.getText());

            Department department =
                    departmentDAO.searchDepartment(
                            id);

            if(department != null) {

                txtDepartmentName.setText(
                        department.getDepartmentName());

                txtLocation.setText(
                        department.getLocation());

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Department Not Found");
            }
        });

        // CLEAR

        btnClear.addActionListener(e ->
                clearFields());

        loadDepartments();

        setVisible(true);
    }

    private void loadDepartments() {

        model.setRowCount(0);

        List<Department> departments =
                departmentDAO.getAllDepartments();

        for(Department department :
                departments) {

            model.addRow(new Object[] {

                    department.getDepartmentId(),

                    department.getDepartmentName(),

                    department.getLocation()

            });
        }
    }

    private void clearFields() {

        txtDepartmentId.setText("");
        txtDepartmentName.setText("");
        txtLocation.setText("");
    }
}