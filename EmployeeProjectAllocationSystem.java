import java.util.ArrayList;
import java.util.Scanner;

class Employee {

    private int employeeId;
    private String employeeName;
    private String department;

    Employee(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
    }
}

class Project {

    private int projectId;
    private String projectName;
    private int duration;
    private String status;
    private ArrayList<Employee> teamMembers;

    Project(int projectId, String projectName, int duration) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = "Not Started";
        this.teamMembers = new ArrayList<>();
    }

    public int getProjectId() {
        return projectId;
    }

    public boolean assignEmployee(Employee employee) {

        for (Employee member : teamMembers) {
            if (member.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee is already assigned to this project.");
                return false;
            }
        }

        teamMembers.add(employee);
        System.out.println(employee.getEmployeeName() +
                " assigned successfully.");
        return true;
    }

    public void updateStatus(String status) {
        this.status = status;
        System.out.println("Project status updated successfully.");
    }

    public void displayProjectReport() {

        System.out.println("\n===== PROJECT ALLOCATION REPORT =====");
        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Status: " + status);

        System.out.println("\nTeam Members:");

        if (teamMembers.isEmpty()) {
            System.out.println("No employees assigned.");
        } else {
            for (Employee employee : teamMembers) {
                employee.displayEmployee();
                System.out.println("--------------------");
            }
        }

        System.out.println("Total Team Members: " + teamMembers.size());
    }
}

class Team extends Project {

    private String teamName;

    Team(int projectId, String projectName, int duration, String teamName) {
        super(projectId, projectName, duration);
        this.teamName = teamName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void displayTeamDetails() {
        System.out.println("Team Name: " + teamName);
        displayProjectReport();
    }
}

class ProjectManager extends Employee {

    private String managerRole;

    ProjectManager(int employeeId, String employeeName,
                   String department, String managerRole) {
        super(employeeId, employeeName, department);
        this.managerRole = managerRole;
    }

    public void assignEmployeeToProject(Project project, Employee employee) {
        System.out.println("\nProject Manager: " + managerRole);
        project.assignEmployee(employee);
    }

    public void generateReport(Project project) {
        project.displayProjectReport();
    }
}

public class EmployeeProjectAllocationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Team team = new Team(101, "Smart CRM System", 6, "Development Team");

        ProjectManager manager = new ProjectManager(
                1, "Rahul", "IT", "Project Manager");

        Employee employee1 = new Employee(201, "Priya", "CSE");
        Employee employee2 = new Employee(202, "Arjun", "Testing");
        Employee employee3 = new Employee(203, "Sneha", "Design");

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE PROJECT ALLOCATION =====");
            System.out.println("1. Display Available Employees");
            System.out.println("2. Assign Employee to Project");
            System.out.println("3. Update Project Status");
            System.out.println("4. Display Project Report");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Employees:");

                    employee1.displayEmployee();
                    System.out.println();

                    employee2.displayEmployee();
                    System.out.println();

                    employee3.displayEmployee();
                    break;

                case 2:
                    System.out.println("\nSelect Employee:");
                    System.out.println("1. Priya");
                    System.out.println("2. Arjun");
                    System.out.println("3. Sneha");

                    System.out.print("Enter Employee Choice: ");
                    int employeeChoice = sc.nextInt();

                    Employee selectedEmployee;

                    if (employeeChoice == 1) {
                        selectedEmployee = employee1;
                    } else if (employeeChoice == 2) {
                        selectedEmployee = employee2;
                    } else if (employeeChoice == 3) {
                        selectedEmployee = employee3;
                    } else {
                        System.out.println("Invalid Employee Choice.");
                        break;
                    }

                    manager.assignEmployeeToProject(team, selectedEmployee);
                    break;

                case 3:
                    sc.nextLine();

                    System.out.print("Enter New Project Status: ");
                    String status = sc.nextLine();

                    team.updateStatus(status);
                    break;

                case 4:
                    System.out.println("Project Manager Details:");
                    manager.displayEmployee();

                    System.out.println("Role: Project Manager");
                    System.out.println("Team Name: " + team.getTeamName());

                    manager.generateReport(team);
                    break;

                case 5:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}