import office.Service;
import org.junit.jupiter.api.*;
import java.sql.*;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    private Connection con;

    @BeforeEach
    void setUp() throws SQLException {
        con = DriverManager.getConnection("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
        try (Statement stm = con.createStatement()) {
            stm.execute("CREATE TABLE Department(ID INT PRIMARY KEY, NAME VARCHAR(255))");
            stm.execute("CREATE TABLE Employee(ID INT PRIMARY KEY, NAME VARCHAR(255), DepartmentID INT)");
            stm.execute("INSERT INTO Department VALUES(1, 'IT')");
            stm.execute("INSERT INTO Employee VALUES(1, 'Liz', 1)");
        }
    }

    @Test
    @DisplayName("Проверка: при удалении отдела удаляются сотрудники")
    void testRemoveDepartmentCascade() throws SQLException {
        Service.removeDepartment(con, 1);
        assertEquals(0, Service.getEmployeeCountByDept(con, 1), "Сотрудники не были удалены!");
    }

    @AfterEach
    void tearDown() throws SQLException { con.close(); }
}