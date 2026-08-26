import java.util.Scanner;

class EmployeeSalary
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int empNo;
        String empName;
        double basicSalary, houseRent, DA, grossSalary;

        for(int i = 1; i <= 10; i++)
        {
            System.out.println("\nEnter details of Employee " + i);

            System.out.print("Enter Employee Number: ");
            empNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            empName = sc.nextLine();

            System.out.print("Enter Basic Salary: ");
            basicSalary = sc.nextDouble();

            // Calculate House Rent (10% of Basic Salary)
            houseRent = basicSalary * 10 / 100;

            // Calculate DA (15% of Basic Salary)
            DA = basicSalary * 15 / 100;

            // Calculate Gross Salary
            grossSalary = basicSalary + houseRent + DA;

            System.out.println("\n--- Employee Details ---");
            System.out.println("Employee Number : " + empNo);
            System.out.println("Employee Name   : " + empName);
            System.out.println("Gross Salary    : " + grossSalary);
        }

        sc.close();
    }
}