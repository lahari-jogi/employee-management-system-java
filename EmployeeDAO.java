import java.sql.*;

public class EmployeeDAO {


    // Add Employee Method
    public void addEmployee(Employee emp) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employees(name, department, salary) VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, emp.getName());
            pst.setString(2, emp.getDepartment());
            pst.setDouble(3, emp.getSalary());

            pst.executeUpdate();

            System.out.println("✓ Employee Added Successfully!");

            con.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    // View Employees Method
public void viewEmployees() {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees";

        PreparedStatement pst = con.prepareStatement(query);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));

            System.out.println("---------------------------");
        }

        con.close();

    } catch (Exception e) {

        System.out.println(e);

    }
}

// Delete Employee Method
public void deleteEmployee(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM employees WHERE id = ?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("✓ Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }

        con.close();

    } catch (Exception e) {

        System.out.println(e);

    }
}

// Update Employee Method
public void updateEmployee(int id, String newDepartment, double newSalary) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "UPDATE employees SET department = ?, salary = ? WHERE id = ?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, newDepartment);
        pst.setDouble(2, newSalary);
        pst.setInt(3, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {

            System.out.println("✓ Employee Updated Successfully!");

        } else {

            System.out.println("Employee Not Found!");
        }

        con.close();

    } catch (Exception e) {

        System.out.println(e);

    }
}

// Search Employee Method
public void searchEmployee(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees WHERE id = ?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            System.out.println("\n✓ Employee Found!");

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));

        } else {

            System.out.println("Employee Not Found!");
        }

        con.close();

    } catch (Exception e) {

        System.out.println("Something went wrong!");
    }
}

// Count Total Employees
public void countEmployees() {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT COUNT(*) AS total FROM employees";

        PreparedStatement pst = con.prepareStatement(query);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            System.out.println("\nTotal Employees: " +
                    rs.getInt("total"));
        }

        con.close();

    } catch (Exception e) {

        System.out.println("Something went wrong!");
    }
}
// Search by Department
public void searchByDepartment(String department) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees WHERE department = ?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, department);

        ResultSet rs = pst.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));

            System.out.println("====================================");
        }

        if (!found) {

            System.out.println("No Employees Found!");
        }

        con.close();

    } catch (Exception e) {

        System.out.println("Something went wrong!");
    }
}
}
