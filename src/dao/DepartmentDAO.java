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

    // ADD DEPARTMENT

    public boolean addDepartment(Department department) {

        String sql =
                "INSERT INTO departments " +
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

    // UPDATE DEPARTMENT

    public boolean updateDepartment(
            Department department) {

        String sql =
                "UPDATE departments SET " +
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

    // DELETE DEPARTMENT

    public boolean deleteDepartment(int id) {

        String sql =
                "DELETE FROM departments " +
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

    // SEARCH DEPARTMENT

    public Department searchDepartment(int id) {

        String sql =
                "SELECT * FROM departments " +
                "WHERE DepartmentID=?";

        try {

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                Department department =
                        new Department();

                department.setDepartmentId(
                        rs.getInt("DepartmentID"));

                department.setDepartmentName(
                        rs.getString("DepartmentName"));

                department.setLocation(
                        rs.getString("Location"));

                return department;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // GET ALL DEPARTMENTS

    public ArrayList<Department>
    getAllDepartments() {

        ArrayList<Department> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM departments";

        try {

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Department department =
                        new Department();

                department.setDepartmentId(
                        rs.getInt("DepartmentID"));

                department.setDepartmentName(
                        rs.getString("DepartmentName"));

                department.setLocation(
                        rs.getString("Location"));

                list.add(department);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
}