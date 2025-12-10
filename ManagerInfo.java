import java.util.Scanner;

public class ManagerInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of managers: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        Manager[] M = new Manager[n];

        for (int i = 0; i < M.length; i++) {
            System.out.println(" Enter details for Manager " + (i + 1));

            System.out.print("Enter the name of the employee: ");
            String name = sc.nextLine();

            System.out.print("Enter the ID of the employee: ");
            int empId = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter the department of the employee: ");
            String dept = sc.nextLine();

            System.out.print("Enter the salary of the employee: ");
            double s = sc.nextDouble();

            System.out.print("Enter the bonus of the employee: ");
            double b = sc.nextDouble();
            sc.nextLine(); 

            M[i] = new Manager(name, empId, dept, s, b);
        }

        // Find the manager with the highest total salary
        Manager highest = M[0];
        for (int i = 1; i < M.length; i++) {
            if (M[i].TotalSal() > highest.TotalSal()) {
                highest = M[i];
            }
        }

        System.out.println("Manager with the highest total salary:");
        System.out.println(highest);
    }
}

