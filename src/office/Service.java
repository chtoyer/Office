package office;

import java.sql.*;

public class Service {

    public static int getEmployeeCountByDept(Connection con, int deptId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Employee WHERE DepartmentID = ?";
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, deptId);
            try (ResultSet rs = stm.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public static void createDB() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            Statement stm = con.createStatement();
            stm.executeUpdate("DROP TABLE Department IF EXISTS");
            stm.executeUpdate("CREATE TABLE Department(ID INT PRIMARY KEY, NAME VARCHAR(255))");
            stm.executeUpdate("INSERT INTO Department VALUES(1,'Accounting')");
            stm.executeUpdate("INSERT INTO Department VALUES(2,'IT')");
            stm.executeUpdate("INSERT INTO Department VALUES(3,'HR')");

            stm.executeUpdate("DROP TABLE Employee IF EXISTS");
            stm.executeUpdate("CREATE TABLE Employee(ID INT PRIMARY KEY, NAME VARCHAR(255), DepartmentID INT)");
            stm.executeUpdate("INSERT INTO Employee VALUES(1,'Pete',1)");
            stm.executeUpdate("INSERT INTO Employee VALUES(2,'Ann',1)");

            stm.executeUpdate("INSERT INTO Employee VALUES(3,'Liz',2)");
            stm.executeUpdate("INSERT INTO Employee VALUES(4,'Tom',2)");

            stm.executeUpdate("INSERT INTO Employee VALUES(5,'Todd',3)");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void addDepartment(Connection con, Department d) throws SQLException {
        try (PreparedStatement stm = con.prepareStatement("INSERT INTO Department VALUES(?,?)")) {
            stm.setInt(1, d.departmentID);
            stm.setString(2, d.getName());
            stm.executeUpdate();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void removeDepartment(Connection con, int departmentId) throws SQLException {
        try (PreparedStatement stm = con.prepareStatement("DELETE FROM Employee WHERE DepartmentID = ?")) {
            stm.setInt(1, departmentId);
            stm.executeUpdate();
        }
        try (PreparedStatement stm = con.prepareStatement("DELETE FROM Department WHERE ID = ?")) {
            stm.setInt(1, departmentId);
            stm.executeUpdate();
        }
    }

    public static void addEmployee(Connection con, Employee empl) throws SQLException {
        try (PreparedStatement stm = con.prepareStatement("INSERT INTO Employee VALUES(?,?,?)")) {
            stm.setInt(1, empl.getEmployeeId());
            stm.setString(2, empl.getName());
            stm.setInt(3, empl.getDepartmentId());
            stm.executeUpdate();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void removeEmployee(Employee empl) {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            PreparedStatement stm = con.prepareStatement("DELETE FROM Employee WHERE ID=?");
            stm.setInt(1, empl.getEmployeeId());
            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}