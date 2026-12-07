
class EmployeeBonus {

    // Calculate bonus using salary and performance rating
    double calculateBonus(double salary, int performanceRating) {
        if (performanceRating >= 5) {
            return salary * 0.20;
        } else if (performanceRating >= 3) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    // Calculate bonus using salary and years of experience
    double calculateBonus(double salary, double yearsOfExperience) {
        if (yearsOfExperience >= 10) {
            return salary * 0.20;
        } else if (yearsOfExperience >= 5) {
            return salary * 0.15;
        } else {
            return salary * 0.05;
        }
    }

    // Calculate bonus using salary, performance rating and experience
    double calculateBonus(double salary, int performanceRating,
                          double yearsOfExperience) {

        double bonusPercentage;

        if (performanceRating >= 5 && yearsOfExperience >= 5) {
            bonusPercentage = 0.25;
        } else if (performanceRating >= 4 && yearsOfExperience >= 3) {
            bonusPercentage = 0.15;
        } else {
            bonusPercentage = 0.05;
        }

        return salary * bonusPercentage;
    }
}

public class EmployeeBonusCalculation {
    public static void main(String[] args) {

        EmployeeBonus employee = new EmployeeBonus();

        double salary = 50000;

        double bonus1 = employee.calculateBonus(salary, 5);

        double bonus2 = employee.calculateBonus(salary, 7.0);

        double bonus3 = employee.calculateBonus(salary, 5, 7.0);

        System.out.println("Employee Salary: Rs. " + salary);

        System.out.println("\nBonus Based on Performance Rating: Rs. " + bonus1);

        System.out.println("Bonus Based on Experience: Rs. " + bonus2);

        System.out.println("Bonus Based on Performance and Experience: Rs. " + bonus3);
    }
}
