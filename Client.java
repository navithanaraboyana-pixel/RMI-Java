
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to the RMI Registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Get the remote object
            Calculator stub = (Calculator) registry.lookup("calculatorService");

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter first Number:");
            int a = sc.nextInt();

            System.out.println("Enter second Number:");
            int b = sc.nextInt();

            System.out.println("Choose Operation: add, subtract, multiply, divide");
            String operation = sc.next();

            switch (operation.toLowerCase()) {
                case "add":
                    System.out.println("Addition: " + stub.add(a, b));
                    break;

                case "subtract":
                    System.out.println("Subtraction: " + stub.subtract(a, b));
                    break;

                case "multiply":
                    System.out.println("Multiplication: " + stub.multiply(a, b));
                    break;

                case "divide":
                    System.out.println("Division: " + stub.divide(a, b));
                    break;

                default:
                    System.out.println("Invalid Operation");
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
