package dao;

import database.DatabaseConnection;
import model.Bill;

import java.sql.*;
import java.util.ArrayList;

public class BillDAO {

    private Connection conn;

    public BillDAO() {

        conn = DatabaseConnection.getConnection();

    }

    // GENERATE BILL

    public boolean addBill(Bill bill) {

        String billSql =
                "INSERT INTO Bills " +
                "(AppointmentID, Amount, PaymentStatus, BillDate) " +
                "VALUES (?, ?, ?, ?)";



        try {

            conn.setAutoCommit(false);

            System.out.println(
                    "===== TRANSACTION STARTED =====");

            // INSERT BILL

            PreparedStatement billPst =
                    conn.prepareStatement(
                            billSql,
                            Statement.RETURN_GENERATED_KEYS);

            billPst.setInt(
                    1,
                    bill.getAppointmentId());

            billPst.setDouble(
                    2,
                    bill.getAmount());

            billPst.setString(
                    3,
                    bill.getPaymentStatus());

            billPst.setString(
                    4,
                    bill.getBillDate());

            int billInserted =
                    billPst.executeUpdate();

            if(billInserted > 0){

                ResultSet rs =
                        billPst.getGeneratedKeys();

                if(rs.next()){

                    int billId =
                            rs.getInt(1);

                    System.out.println(
                            "Bill ID "
                            + billId
                            + " inserted successfully");
                }
            }

            // UPDATE APPOINTMENT STATUS

            if(billInserted > 0) {

                conn.commit();

                System.out.println(
                        "===== TRANSACTION COMMITTED =====");

                conn.setAutoCommit(true);

                return true;
            }

            conn.rollback();
            conn.setAutoCommit(true);

            System.out.println(
                    "===== TRANSACTION ROLLED BACK =====");

        } catch (SQLException e) {

            try {

                conn.rollback();
                conn.setAutoCommit(true);

                System.out.println(
                        "===== TRANSACTION ROLLED BACK =====");

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            System.out.println(
                    "Database Error: "
                    + e.getMessage());
        }

        return false;
    }

    // UPDATE PAYMENT STATUS

    public boolean updatePaymentStatus(
            int billId,
            String status) {

        String sql =
                "UPDATE bills " +
                "SET PaymentStatus=? " +
                "WHERE BillID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, status);

            pst.setInt(2, billId);
            
            boolean updated =
                    pst.executeUpdate() > 0;

            if(updated){

                System.out.println(
                        "Bill "
                        + billId
                        + " marked as "
                        + status);

               
                String checkSql =
                        "SELECT a.Status " +
                        "FROM Appointments a " +
                        "JOIN Bills b " +
                        "ON a.AppointmentID = b.AppointmentID " +
                        "WHERE b.BillID=?";

                PreparedStatement checkPst =
                        conn.prepareStatement(checkSql);

                checkPst.setInt(1, billId);

                ResultSet rs =
                        checkPst.executeQuery();

                if(rs.next()){

                    System.out.println(
                            "Appointment Status After Trigger = "
                            + rs.getString("Status"));
                }
            }
            

            return updated;
            
            //return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // SEARCH BILL

    public Bill searchBill(int billId) {

        String sql =
                "SELECT * FROM bills " +
                "WHERE BillID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, billId);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Bill bill = new Bill();

                bill.setBillId(
                        rs.getInt("BillID"));

                bill.setAppointmentId(
                        rs.getInt("AppointmentID"));

                bill.setAmount(
                        rs.getDouble("Amount"));

                bill.setPaymentStatus(
                        rs.getString("PaymentStatus"));

                bill.setBillDate(
                        rs.getString("BillDate"));

                return bill;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // GET ALL BILLS

    public ArrayList<Bill> getAllBills() {

        ArrayList<Bill> list =
                new ArrayList<>();

        String sql =
                "SELECT *\r\n"
                + "FROM bills\r\n"
                + "ORDER BY BillID DESC";

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Bill bill =
                        new Bill();

                bill.setBillId(
                        rs.getInt("BillID"));

                bill.setAppointmentId(
                        rs.getInt("AppointmentID"));

                bill.setAmount(
                        rs.getDouble("Amount"));

                bill.setPaymentStatus(
                        rs.getString("PaymentStatus"));

                bill.setBillDate(
                        rs.getString("BillDate"));

                list.add(bill);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
    public boolean billExists(
            int appointmentId){

        String sql =
                "SELECT * FROM Bills " +
                "WHERE AppointmentID=?";

        try{

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, appointmentId);

            ResultSet rs =
                    pst.executeQuery();

            return rs.next();

        }catch(SQLException e){

            e.printStackTrace();
        }

        return false;
    }
    
    
}