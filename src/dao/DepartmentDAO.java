package dao;

import database.DatabaseConnection;
import model.Department;

import java.sql.*;
import java.util.ArrayList;

public class DepartmentDAO {

    private Connection conn;

    public DepartmentDAO() {

        conn = DatabaseConnection.getConnection();
    }

    public boolean addDepartment(
            Department department) {

        String sql =
                "INSERT INTO Departments " +
                "(DepartmentName, Location) " +
                "VALUES (?, ?)";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    department.getDepartmentName());

            pst.setString(2,
                    department.getLocation());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
    public boolean updateDepartment(
            Department department) {

        String sql =
                "UPDATE Departments SET " +
                "DepartmentName=?, Location=? " +
                "WHERE DepartmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    department.getDepartmentName());

            pst.setString(2,
                    department.getLocation());

            pst.setInt(3,
                    department.getDepartmentId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteDepartment(int id) {

        String sql =
                "DELETE FROM Departments " +
                "WHERE DepartmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
    public Department searchDepartment(int id) {

        String sql =
                "SELECT * FROM Departments " +
                "WHERE DepartmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Department d =
                        new Department();

                d.setDepartmentId(
                        rs.getInt("DepartmentID"));

                d.setDepartmentName(
                        rs.getString("DepartmentName"));

                d.setLocation(
                        rs.getString("Location"));

                return d;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
    

    public ArrayList<Department>
    getAllDepartments() {

        ArrayList<Department> list =
                new ArrayList<>();

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM Departments");

            while(rs.next()) {

                Department d =
                        new Department();

                d.setDepartmentId(
                        rs.getInt("DepartmentID"));

                d.setDepartmentName(
                        rs.getString("DepartmentName"));

                d.setLocation(
                        rs.getString("Location"));

                list.add(d);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
}