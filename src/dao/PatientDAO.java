package dao;

import database.DatabaseConnection;
import model.Patient;

import java.sql.*;
import java.util.ArrayList;

public class PatientDAO {

    private Connection conn;

    
    public PatientDAO() {
        conn = DatabaseConnection.getConnection();
        
    }

    public boolean addPatient(Patient patient) {

        String sql =
                "INSERT INTO patients " +
                "(FirstName, LastName, Gender, DateOfBirth, Phone, Email, Address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, patient.getFirstName());
            pst.setString(2, patient.getLastName());
            pst.setString(3, patient.getGender());
            pst.setString(4, patient.getDateOfBirth());
            pst.setString(5, patient.getPhone());
            pst.setString(6, patient.getEmail());
            pst.setString(7, patient.getAddress());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deletePatient(int id) {

        String sql =
                "DELETE FROM patients WHERE PatientID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            if(e.getMessage().contains(
                    "foreign key constraint")){

                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "Cannot delete patient because appointments exist for this patient.",
                        "Delete Failed",
                        javax.swing.JOptionPane.ERROR_MESSAGE);

            }else{

                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Database Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }

        return false;
    }
    public boolean updatePatient(Patient patient) {

        String sql =
                "UPDATE patients SET " +
                "FirstName=?, LastName=?, Gender=?, " +
                "DateOfBirth=?, Phone=?, Email=?, Address=? " +
                "WHERE PatientID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, patient.getFirstName());
            pst.setString(2, patient.getLastName());
            pst.setString(3, patient.getGender());
            pst.setString(4, patient.getDateOfBirth());
            pst.setString(5, patient.getPhone());
            pst.setString(6, patient.getEmail());
            pst.setString(7, patient.getAddress());
            pst.setInt(8, patient.getPatientId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
    public Patient searchPatient(int id) {

        String sql =
                "SELECT * FROM patients WHERE PatientID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Patient patient =
                        new Patient();

                patient.setPatientId(
                        rs.getInt("PatientID"));

                patient.setFirstName(
                        rs.getString("FirstName"));

                patient.setLastName(
                        rs.getString("LastName"));

                patient.setGender(
                        rs.getString("Gender"));

                patient.setDateOfBirth(
                        rs.getString("DateOfBirth"));

                patient.setPhone(
                        rs.getString("Phone"));

                patient.setEmail(
                        rs.getString("Email"));

                patient.setAddress(
                        rs.getString("Address"));

                return patient;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
    
    
    public Patient searchPatientProcedure(
            int patientId) {

        try {

        
            CallableStatement cst =
                    conn.prepareCall(
                            "{CALL SearchPatientById(?)}");

            cst.setInt(1, patientId);

            ResultSet rs =
                    cst.executeQuery();
            
            System.out.println(
                    "Calling Stored Procedure: SearchPatientById");

            if(rs.next()) {

                Patient patient =
                        new Patient();

                patient.setPatientId(
                        rs.getInt("PatientID"));

                patient.setFirstName(
                        rs.getString("FirstName"));

                patient.setLastName(
                        rs.getString("LastName"));

                patient.setGender(
                        rs.getString("Gender"));

                patient.setDateOfBirth(
                        rs.getString("DateOfBirth"));

                patient.setPhone(
                        rs.getString("Phone"));

                patient.setEmail(
                        rs.getString("Email"));

                patient.setAddress(
                        rs.getString("Address"));

                System.out.println(
                        "Patient ID "
                        + patientId
                        + " found using SearchPatientById procedure");

                return patient;
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public ArrayList<Patient> getAllPatients() {

        ArrayList<Patient> list =
                new ArrayList<>();

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM patients");

            while(rs.next()) {

                Patient p = new Patient();

                p.setPatientId(
                        rs.getInt("PatientID"));

                p.setFirstName(
                        rs.getString("FirstName"));

                p.setLastName(
                        rs.getString("LastName"));

                p.setGender(
                        rs.getString("Gender"));

                p.setDateOfBirth(
                        rs.getString("DateOfBirth"));

                p.setPhone(
                        rs.getString("Phone"));

                p.setEmail(
                        rs.getString("Email"));

                p.setAddress(
                        rs.getString("Address"));

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    
  
}