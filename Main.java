import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Login login = new Login();

boolean access = login.authenticate();

if (!access) {
    return;
}

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n====================================");

            System.out.println("\n===== Employee Management System =====");

            System.out.println("\n====================================");

            System.out.println("1.Add Employee");
            System.out.println("2.View Employees");
            System.out.println("3.Delete Employee");
            System.out.println("4.Update Employee");
            System.out.println("5.Search Employee");
            System.out.println("6.Count Employees");
            System.out.println("7.Search by Department");
            System.out.println("8.Exit");
            System.out.println("====================================");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
String name = sc.nextLine();

if (name.isEmpty()) {

    System.out.println("Name cannot be empty!");
    break;
}

System.out.print("Enter Department: ");
String department = sc.nextLine();

if (department.isEmpty()) {

    System.out.println("Department cannot be empty!");
    break;
}

System.out.print("Enter Salary: ");
double salary = sc.nextDouble();

if (salary < 0) {

    System.out.println("Salary cannot be negative!");
    break;
}

                    Employee emp = new Employee(
                            0,
                            name,
                            department,
                            salary
                    );

                    dao.addEmployee(emp);

                    break;

                case 2:

                    dao.viewEmployees();

                    break;

                case 3:

                    System.out.print("Enter Employee ID to Delete: ");

                    int id = sc.nextInt();

                    dao.deleteEmployee(id);

                    break;
                case 4:
                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();
                    dao.updateEmployee(updateId, newDepartment, newSalary);
                    break;

                case 5:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();
                    dao.searchEmployee(searchId);
                    break;

                case 6:
                    dao.countEmployees();
                    break;

                case 7:
                     sc.nextLine();
                     System.out.print("Enter Department: ");
                      String dept = sc.nextLine();
                      dao.searchByDepartment(dept);
                      break;

                case 8:

                    System.out.println("Exiting Program...");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}