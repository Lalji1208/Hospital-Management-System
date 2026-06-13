package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import dao.AppointmentDAO;
import dao.BillDAO;
import model.Bill;

import java.util.ArrayList;

public class BillingForm extends JFrame {

    private JTextField txtBillId;
    private JComboBox<String> cmbAppointment;
    private JTextField txtAmount;
    private JTextField txtBillDate;
    private JTextField txtSearchBillId;

    private JComboBox<String> cmbPaymentStatus;

    private JTable table;
    private DefaultTableModel model;
    private BillDAO billDAO;
    private int selectedBillId = -1;
    private AppointmentDAO appointmentDAO;
    
    
    
    
    public BillingForm() {
    	
    	appointmentDAO =
    	        new AppointmentDAO();

        setTitle("Billing Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color primaryColor = new Color(41, 128, 185);
        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "BILLING MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(primaryColor);
        title.setPreferredSize(new Dimension(1000,60));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel =
                new JPanel(new GridLayout(0,2,15,15));

        formPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        formPanel.setBackground(bgColor);

        txtBillId = new JTextField();
        txtBillId.setEditable(false);
        cmbAppointment = new JComboBox<>();
        txtAmount = new JTextField();
        txtBillDate = new JTextField();
        txtBillDate.setEditable(false);
        txtSearchBillId = new JTextField(10);

        txtBillDate.setText(
                java.time.LocalDate.now()
                        .toString());

        cmbPaymentStatus = new JComboBox<>();

        cmbPaymentStatus.addItem("Pending");
        cmbPaymentStatus.addItem("Paid");
        cmbPaymentStatus.setEnabled(false);

        formPanel.add(new JLabel("Appointment"));
        formPanel.add(cmbAppointment);

        formPanel.add(new JLabel("Amount"));
        formPanel.add(txtAmount);

        formPanel.add(new JLabel("Payment Status"));
        formPanel.add(cmbPaymentStatus);

        formPanel.add(new JLabel("Bill Date"));
        formPanel.add(txtBillDate);

        JPanel buttonPanel = new JPanel();

        JButton btnGenerate =
                new JButton("Generate Bill");

        JButton btnUpdate =
                new JButton("Mark As Paid");
        btnUpdate.setEnabled(false);

        JButton btnSearch =
                new JButton("Search");
        JPanel searchPanel = new JPanel();

        searchPanel.add(
                new JLabel("Search Bill ID"));

        searchPanel.add(
                txtSearchBillId);

        searchPanel.add(
                btnSearch);



        JButton btnClear =
                new JButton("Clear");

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnClear);

        model = new DefaultTableModel(){

            @Override
            public boolean isCellEditable(
                    int row,
                    int column){

                return false;
            }
        };

        model.addColumn("Bill ID");
        model.addColumn("Appointment ID");
        model.addColumn("Amount");
        model.addColumn("Payment Status");
        model.addColumn("Bill Date");

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(formPanel,
                BorderLayout.CENTER);

        JPanel southPanel =
                new JPanel(new BorderLayout());

        southPanel.add(
                buttonPanel,
                BorderLayout.NORTH);

        southPanel.add(
                searchPanel,
                BorderLayout.SOUTH);

        topPanel.add(
                southPanel,
                BorderLayout.SOUTH);

        mainPanel.add(topPanel,
                BorderLayout.NORTH);

        mainPanel.add(scrollPane,
                BorderLayout.CENTER);

        add(mainPanel);

        btnGenerate.addActionListener(e -> {

            try{
            	
            	if(txtAmount.getText().trim().isEmpty()) {

            	    JOptionPane.showMessageDialog(
            	            this,
            	            "Please enter bill amount");

            	    return;
            	}

                Bill bill = new Bill();
                
                if(cmbAppointment.getSelectedItem() == null){

                    JOptionPane.showMessageDialog(
                            this,
                            "No appointment selected");

                    return;
                }

                String appointmentText =
                        cmbAppointment.getSelectedItem().toString();

                String firstPart =
                        appointmentText.split("-")[0].trim();

                int appointmentId =
                        Integer.parseInt(
                                firstPart.replace("Appointment", "")
                                         .trim());
                

                bill.setAppointmentId(
                        appointmentId);

                bill.setAmount(
                        Double.parseDouble(
                                txtAmount.getText()));

                bill.setPaymentStatus(
                		 "Pending");

                bill.setBillDate(
                        txtBillDate.getText());

                if(billDAO.billExists(
                        appointmentId)){

                    JOptionPane.showMessageDialog(
                            this,
                            "Bill already exists for this appointment");

                    return;
                }
                
                boolean success =
                        billDAO.addBill(bill);
                
                

                if(success){

                    JOptionPane.showMessageDialog(
                            this,
                            "Bill Generated Successfully");

                    loadBills();

                    loadAppointments();

                    txtAmount.setText("");

                    cmbPaymentStatus.setSelectedItem(
                            "Pending");
                    
                    cmbPaymentStatus.setEnabled(false);
                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            "Bill Generation Failed");
                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        });

        btnUpdate.addActionListener(e -> {

            if(selectedBillId == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Select a bill first");

                return;
            }

            String status =
                    cmbPaymentStatus
                            .getSelectedItem()
                            .toString();
            
            if(status.equals("Pending")){

                JOptionPane.showMessageDialog(
                        this,
                        "Please change status to Paid first");

                return;
            }

            boolean success =
                    billDAO.updatePaymentStatus(
                            selectedBillId,
                            status);

            if(success){

                JOptionPane.showMessageDialog(
                        this,
                        "Payment Status Updated");
                
                

                loadBills();
                table.clearSelection();
                

                selectedBillId = -1;

                btnUpdate.setEnabled(false);
                txtBillId.setText("");
                txtSearchBillId.setText("");
                txtAmount.setText("");

                cmbPaymentStatus.setSelectedIndex(0);
                cmbPaymentStatus.setEnabled(false);

                cmbAppointment.setEnabled(true);
                loadAppointments();

                txtBillDate.setText(
                        java.time.LocalDate.now().toString());

            }else{

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed");
            }
        });

        btnSearch.addActionListener(e -> {
        	

            try{

                int billId =
                        Integer.parseInt(
                                txtSearchBillId.getText());

                Bill bill =
                        billDAO.searchBill(billId);

                if(bill != null){

                    txtBillId.setText(
                            String.valueOf(
                                    bill.getBillId()));

                    txtAmount.setText(
                            String.valueOf(
                                    bill.getAmount()));

                    cmbPaymentStatus.setSelectedItem(
                            bill.getPaymentStatus());

                    txtBillDate.setText(
                            bill.getBillDate());

                    selectedBillId =
                            bill.getBillId();
                    
                    cmbAppointment.removeAllItems();

                    cmbAppointment.addItem(
                            "Appointment "
                            + bill.getAppointmentId());

                    cmbAppointment.setSelectedIndex(0);

                    cmbAppointment.setEnabled(false);
                    
                   

                    if(bill.getPaymentStatus().equals("Paid")){

                        btnUpdate.setEnabled(false);

                    }else{

                        btnUpdate.setEnabled(true);
                    }
                    
                    for(int i = 0;
                    	    i < model.getRowCount();
                    	    i++){

                    	    int tableBillId =
                    	            Integer.parseInt(
                    	                    model.getValueAt(i,0)
                    	                         .toString());

                    	    if(tableBillId ==
                    	            bill.getBillId()){

                    	        table.setRowSelectionInterval(
                    	                i,
                    	                i);

                    	        table.scrollRectToVisible(
                    	                table.getCellRect(
                    	                        i,
                    	                        0,
                    	                        true));

                    	        break;
                    	    }
                    	}

                    JOptionPane.showMessageDialog(
                            this,
                            "Bill Found");

                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            "Bill Not Found");
                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid Bill ID");
            }
        });

        btnClear.addActionListener(e -> {

            txtBillId.setText("");
            txtSearchBillId.setText("");

            txtBillDate.setText(
                    java.time.LocalDate.now()
                            .toString());

            if(cmbAppointment.getItemCount() > 0)
                cmbAppointment.setSelectedIndex(0);

            txtAmount.setText("");

            cmbPaymentStatus.setSelectedIndex(0);
            cmbPaymentStatus.setEnabled(false);

            table.clearSelection();

            selectedBillId = -1;

            btnUpdate.setEnabled(false);
           
            
            cmbAppointment.setEnabled(true);
            loadAppointments();
        });
        billDAO = new BillDAO();
        loadBills();
        loadAppointments();
        table.clearSelection();

        selectedBillId = -1;

        btnUpdate.setEnabled(false);
        
        table.getSelectionModel()
        .addListSelectionListener(e -> {

       if(!e.getValueIsAdjusting()
               && table.getSelectedRow() != -1){

           int row =
                   table.getSelectedRow();

           selectedBillId =
                   Integer.parseInt(
                           model.getValueAt(row,0)
                                .toString());

           txtBillId.setText(
                   model.getValueAt(row,0)
                        .toString());
           
           int appointmentId =
        	        Integer.parseInt(
        	                model.getValueAt(row,1)
        	                     .toString());

           boolean found = false;

           for(int i=0;
               i<cmbAppointment.getItemCount();
               i++){

               String item =
                       cmbAppointment.getItemAt(i);

               if(item.startsWith(
                       appointmentId + " - ")){

                   cmbAppointment.setSelectedIndex(i);

                   found = true;

                   break;
               }
           }

           if(!found){

               cmbAppointment.removeAllItems();

               cmbAppointment.addItem(
                       "Appointment "
                       + appointmentId);

               cmbAppointment.setSelectedIndex(0);
           }

           txtAmount.setText(
                   model.getValueAt(row,2)
                        .toString());

           cmbPaymentStatus.setSelectedItem(
                   model.getValueAt(row,3)
                        .toString());
           cmbPaymentStatus.setEnabled(true);

           txtBillDate.setText(
                   model.getValueAt(row,4)
                        .toString());
           
           cmbAppointment.setEnabled(false);

           String paymentStatus =
        	        model.getValueAt(row,3)
        	             .toString();

           if(paymentStatus.equals("Paid")){

        	    btnUpdate.setEnabled(false);

        	}else{

        	    btnUpdate.setEnabled(true);
        	}
       }
   });
        
        setVisible(true);
    }
    
    private void loadBills(){

        model.setRowCount(0);

        ArrayList<Bill> bills =
                billDAO.getAllBills();

        for(Bill bill : bills){

            model.addRow(new Object[]{

                    bill.getBillId(),
                    bill.getAppointmentId(),
                    bill.getAmount(),
                    bill.getPaymentStatus(),
                    bill.getBillDate()
            });
        }
    }
    
    private void loadAppointments(){

        cmbAppointment.removeAllItems();

        for(String item :
                appointmentDAO
                        .getScheduledAppointments()){

            cmbAppointment.addItem(item);
        }
    }
}