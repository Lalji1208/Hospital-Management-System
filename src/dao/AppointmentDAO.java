package dao;

import database.DatabaseConnection;
import model.Appointment;

import java.sql.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class AppointmentDAO {

    private Connection conn;
    

    public AppointmentDAO() {

        conn = DatabaseConnection.getConnection();
        

        
    }

    // ADD APPOINTMENT
    public boolean addAppointment(Appointment appointment) {

        try {

            CallableStatement cs =
                    conn.prepareCall(
                    "{CALL BookAppointment(?,?,?)}");

            cs.setInt(
                    1,
                    appointment.getPatientId());

            cs.setInt(
                    2,
                    appointment.getDoctorId());

            cs.setString(
                    3,
                    appointment.getAppointmentDate());

            System.out.println(
                    "Calling Stored Procedure: BookAppointment");

            cs.execute();

            System.out.println(
                    "BookAppointment Stored Procedure Executed Successfully");

            return true;

        } catch (SQLException e) {

        	 javax.swing.JOptionPane.showMessageDialog(
        	            null,
        	            e.getMessage(),
        	            "Database Error",
        	            javax.swing.JOptionPane.ERROR_MESSAGE);
        	 
        	 System.out.println(
        		        "Stored Procedure Execution Failed");

        		System.out.println(
        		        e.getMessage());
        }

        return false;
    }



    // UPDATE APPOINTMENT

    public boolean updateAppointment(Appointment appointment) {

        String sql =
                "UPDATE appointments " +
                "SET PatientID=?, DoctorID=?, " +
                "AppointmentDate=?, Status=? " +
                "WHERE AppointmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1,
                    appointment.getPatientId());

            pst.setInt(2,
                    appointment.getDoctorId());

            pst.setString(3,
                    appointment.getAppointmentDate());

            pst.setString(4,
                    appointment.getStatus());

            pst.setInt(5,
                    appointment.getAppointmentId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // CANCEL APPOINTMENT

    public boolean cancelAppointment(int id) {

        String sql =
                "UPDATE appointments " +
                "SET Status='Cancelled' " +
                "WHERE AppointmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        return false;
    }

    // SEARCH APPOINTMENT

    public Appointment searchAppointment(int id) {

        String sql =
                "SELECT * FROM appointments " +
                "WHERE AppointmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Appointment appointment =
                        new Appointment();

                appointment.setAppointmentId(
                        rs.getInt("AppointmentID"));

                appointment.setPatientId(
                        rs.getInt("PatientID"));

                appointment.setDoctorId(
                        rs.getInt("DoctorID"));

                appointment.setAppointmentDate(
                        rs.getString("AppointmentDate"));

                appointment.setStatus(
                        rs.getString("Status"));

                return appointment;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // GET ALL APPOINTMENTS

    public ArrayList<Appointment> getAllAppointments() {

        ArrayList<Appointment> list =
                new ArrayList<>();

        String sql =
                "SELECT " +
                "a.AppointmentID, " +
                "a.PatientID, " +
                "a.DoctorID, " +
                "CONCAT(p.FirstName,' ',p.LastName) AS PatientName, " +
                "CONCAT(d.FirstName,' ',d.LastName) AS DoctorName, " +
                "a.AppointmentDate, " +
                "a.Status " +
                "FROM Appointments a " +
                "JOIN Patients p ON a.PatientID = p.PatientID " +
                "JOIN Doctors d ON a.DoctorID = d.DoctorID " +
                "ORDER BY a.AppointmentID DESC";
        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Appointment appointment =
                        new Appointment();

                appointment.setAppointmentId(
                        rs.getInt("AppointmentID"));

                appointment.setPatientId(
                        rs.getInt("PatientID"));

                appointment.setDoctorId(
                        rs.getInt("DoctorID"));

                appointment.setAppointmentDate(
                        rs.getString("AppointmentDate"));

                appointment.setStatus(
                        rs.getString("Status"));
                
                appointment.setPatientName(
                        rs.getString("PatientName"));

                appointment.setDoctorName(
                        rs.getString("DoctorName"));

                list.add(appointment);
            }

        } catch (SQLException e) {
        	
        	 JOptionPane.showMessageDialog(
        	            null,
        	            e.getMessage(),
        	            "Database Error",
        	            JOptionPane.ERROR_MESSAGE);


            e.printStackTrace();
        }

        return list;
    }
    
    public ArrayList<String> getScheduledAppointments() {

        ArrayList<String> list =
                new ArrayList<>();

        String sql =
        	    "SELECT a.AppointmentID, " +
        	    "CONCAT(p.FirstName,' ',p.LastName) AS PatientName " +
        	    "FROM appointments a " +
        	    "JOIN patients p ON a.PatientID = p.PatientID " +
        	    "LEFT JOIN bills b ON a.AppointmentID = b.AppointmentID " +
        	    "WHERE a.Status='Scheduled' " +
        	    "AND b.AppointmentID IS NULL " +
        	    "ORDER BY a.AppointmentID";

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

            	list.add(
            	        rs.getInt("AppointmentID")
            	        + " - "
            	        + rs.getString("PatientName"));
            }

        } catch(SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
    
    
}