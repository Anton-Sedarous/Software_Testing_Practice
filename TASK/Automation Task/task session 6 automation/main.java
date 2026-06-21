import java.util.Scanner;


public class Main {

 
   public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        try {

            System.out.print("Enter Name: ");

            String name = scanner.nextLine();


            System.out.print("Enter Age: ");

            int age = scanner.nextInt();


            System.out.print("Enter Salary: ");

            double salary = scanner.nextDouble();

            scanner.nextLine();
 

            System.out.print("Enter Employee Type (Developer / Tester): ");

            String type = scanner.nextLine();


            Employee employee;


            if (type.equalsIgnoreCase("Developer")) {

                employee = new Developer(name, age, salary);

            } else if (type.equalsIgnoreCase("Tester")) {
 
               employee = new Tester(name, age, salary);

            } else {
 
               throw new Exception();

            }

 
           employee.printMessage();


        } 
catch (Exception e) {

            System.out.println(
"Invalid choice, please enter Developer or Tester only!"
);

        }


        scanner.close();

    }
}

