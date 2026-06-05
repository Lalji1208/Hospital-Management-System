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

    public boolean generateBill(Bill bill) {

        String sql =
                "INSERT INTO Bills " +
                "(AppointmentID, Amount, " +
                "PaymentStatus, BillDate) " +
                "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1,
                    bill.getAppointmentId());

            pst.setDouble(2,
                    bill.getAmount());

            pst.setString(3,
                    bill.getPaymentStatus());

            pst.setString(4,
                    bill.getBillDate());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // UPDATE PAYMENT STATUS

    public boolean updatePaymentStatus(
            int billId,
            String status) {

        String sql =
                "UPDATE Bills " +
                "SET PaymentStatus=? " +
                "WHERE BillID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, status);

            pst.setInt(2, billId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // SEARCH BILL

    public Bill searchBill(int billId) {

        String sql =
                "SELECT * FROM Bills " +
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
                "SELECT * FROM Bills";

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
}