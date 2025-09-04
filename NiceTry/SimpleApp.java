import java.util.Scanner;

public class SimpleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to My Simple App ===");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Hello, " + name + "! Nice to meet you.");
        scanner.close();
    }
}
