import java.util.Scanner;

class Employee {
    int empId;
    String empName;
    double[] monthlySalary = new double[3];

    double calculateTotalSalary() {
        double total = 0;
        for (double salary : monthlySalary) {
            total += salary;
        }
        return total;
    }


    double calculateAverageSalary() {
        return calculateTotalSalary() / monthlySalary.length;
    }


    int countVowels() {
        int count = 0;
        String name = empName.toLowerCase();

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    String reverseName() {
        String reverse = "";

        for (int i = empName.length() - 1; i >= 0; i--) {
            reverse += empName.charAt(i);
        }

        return reverse;
    }

    void displayDetails() {
        System.out.println("\nEmployee ID : " + empId);
        System.out.println("Employee Name : " + empName);

        System.out.println("\nTotal Salary : " + calculateTotalSalary());
        System.out.println("Average Salary : " + calculateAverageSalary());

        System.out.println("\nNumber of Vowels : " + countVowels());

        System.out.println("\nReversed Name : " + reverseName());
    }
}

public class EmployeeAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Employee ID : ");
        emp.empId = sc.nextInt();

        sc.nextLine(); 

        System.out.print("Employee Name : ");
        emp.empName = sc.nextLine();

        System.out.println("\nEnter 3 Monthly Salaries:");

        for (int i = 0; i < 3; i++) {
            emp.monthlySalary[i] = sc.nextDouble();
        }

        emp.displayDetails();

        sc.close();
    }
}