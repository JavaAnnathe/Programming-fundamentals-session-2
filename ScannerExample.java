import java.util.Scanner; // Import the Scanner class

public class ScannerExample {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Read a whole line (including spaces)

        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Read an integer
        
        System.out.print("Enter your salary: ");
        
        float salary=scanner.nextFloat();
        
        System.out.println("Hello, " + name + "! You are " + age + " years old.");
        
        System.out.println("You earn "+salary +" rupees monthly");
        
        scanner.close(); // Close the scanner to release resources
    }
}