package employee;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] employees =new Employee[100];
        int count = 0;
        while(true) {
            System.out.println("---Employee Management System---");
            System.out.println("1. Add Manager");
            System.out.println("2. Add Developer");
            System.out.println("3. List Employees");
            System.out.println("4. Find Employee with Highest Salary");
            System.out.println("5. Exit");

            System.out.println("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    //create manager
                    System.out.println("Enter name: ");
                    String mName = sc.nextLine();
                    System.out.println("Enter department: ");
                    String mDepartment = sc.nextLine();
                    System.out.println("Enter salary: ");
                    double mSalary = sc.nextDouble();
                    System.out.println("Enter bonus: ");
                    double mBonus = sc.nextDouble();
                    employees[count++] = new Manager(mName, mDepartment, mSalary, mBonus);
                    break;
                case 2:
                    //create dev
                    System.out.println("Enter name: ");
                    String dName = sc.nextLine();
                    System.out.println("Enter department: ");
                    String dDepartment = sc.nextLine();
                    System.out.println("Enter salary: ");
                    double dSalary = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Language: ");
                    String dLang = sc.nextLine();
                    employees[count++] = new Developer(dName, dDepartment, dSalary, dLang);
                    break;
                case 3:
                    //print employees
                    System.out.println("---Employee list---");
                     for(int i=0; i<count; i++) {
                         employees[i].displayInfo();
                         System.out.println();
                     }
                    break;
                case 4:
                    //find employee with the highest salary
                    if (count == 0) {
                        System.out.println("No emplooyees added yet");
                        break;
                    }
                    Employee highest = employees[0];
                    for(int i =0; i< count; i++) {
                        if(employees[i].getSalary() > highest.getSalary()) {
                            highest = employees[i];
                        }
                    }
//                    System.out.println("Highest Salary: " + highest.getSalary());

                    System.out.println("---Employee with Highest Salary---");
                    highest.displayInfo();
                    break;
                case 5:
                    System.out.println("Exiting...Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
