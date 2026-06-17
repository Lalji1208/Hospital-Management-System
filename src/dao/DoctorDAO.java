package dao;

import database.DatabaseConnection;
import model.Doctor;

import java.sql.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DoctorDAO {

    private Connection conn;

    public DoctorDAO() {
    	
        conn = DatabaseConnection.getConnection();
    }

    
    public boolean addDoctor(Doctor doctor) {

        String sql =
                "INSERT INTO doctors " +
                "(FirstName, LastName, Specialization, Phone, Email, DepartmentID) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    doctor.getFirstName());

            pst.setString(2,
                    doctor.getLastName());

            pst.setString(3,
                    doctor.getSpecialization());

            pst.setString(4,
                    doctor.getPhone());

            pst.setString(5,
                    doctor.getEmail());

            pst.setInt(6,
                    doctor.getDepartmentId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

        	 if(e.getMessage().contains("doctors.Phone")) {

        	        JOptionPane.showMessageDialog(
        	                null,
        	                "Phone number already exists.",
        	                "Duplicate Phone",
        	                JOptionPane.ERROR_MESSAGE);

        	    } else if(e.getMessage().contains("doctors.Email")) {

        	        JOptionPane.showMessageDialog(
        	                null,
        	                "Email already exists.",
        	                "Duplicate Email",
        	                JOptionPane.ERROR_MESSAGE);

        	    } else {

        	        JOptionPane.showMessageDialog(
        	                null,
        	                e.getMessage(),
        	                "Database Error",
        	                JOptionPane.ERROR_MESSAGE);
        	    }
        }

        return false;
    }

    public ArrayList<Doctor> getAllDoctors() {

        ArrayList<Doctor> list =
                new ArrayList<>();

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM doctors");

            while(rs.next()) {

                Doctor d =
                        new Doctor();

                d.setDoctorId(
                        rs.getInt("DoctorID"));

                d.setFirstName(
                        rs.getString("FirstName"));

                d.setLastName(
                        rs.getString("LastName"));

                d.setSpecialization(
                        rs.getString("Specialization"));

                d.setPhone(
                        rs.getString("Phone"));

                d.setEmail(
                        rs.getString("Email"));

                d.setDepartmentId(
                        rs.getInt("DepartmentID"));

                list.add(d);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
    public boolean updateDoctor(Doctor doctor) {

        String sql =
                "UPDATE doctors SET " +
                "FirstName=?, LastName=?, " +
                "Specialization=?, Phone=?, Email=?, DepartmentID=? " +
                "WHERE DoctorID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, doctor.getFirstName());
            pst.setString(2, doctor.getLastName());
            pst.setString(3, doctor.getSpecialization());
            pst.setString(4, doctor.getPhone());
            pst.setString(5, doctor.getEmail());
            pst.setInt(6, doctor.getDepartmentId());
            pst.setInt(7, doctor.getDoctorId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteDoctor(int id) {

        String sql =
                "DELETE FROM doctors WHERE DoctorID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch(SQLException e) {

            if(e.getMessage().contains(
                    "foreign key constraint")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Cannot delete doctor because appointments exist for this doctor.",
                        "Delete Failed",
                        JOptionPane.ERROR_MESSAGE);

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        return false;
    }
    
    public Doctor searchDoctor(int id) {

        String sql =
                "SELECT * FROM doctors WHERE DoctorID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Doctor doctor =
                        new Doctor();

                doctor.setDoctorId(
                        rs.getInt("DoctorID"));

                doctor.setFirstName(
                        rs.getString("FirstName"));

                doctor.setLastName(
                        rs.getString("LastName"));

                doctor.setSpecialization(
                        rs.getString("Specialization"));

                doctor.setPhone(
                        rs.getString("Phone"));

                doctor.setEmail(
                        rs.getString("Email"));

                doctor.setDepartmentId(
                        rs.getInt("DepartmentID"));

                return doctor;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
}