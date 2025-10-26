import java.util.Scanner;
import java.util.Stack;

public class assignment {

    public static void main(String[] args) {
        miniBrowser();
    }

    public static void miniBrowser() {
        Scanner input = new Scanner(System.in);
        Stack<String> stack = new Stack<>();

        while (true) {
            System.out.println("\n=== Mini Browser ===");
            System.out.println("1. Enter a URL");
            System.out.println("2. Back to previous URL");
            System.out.println("3. Show current URL");
            System.out.println("4. Show history");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter URL: ");
                    String url = input.nextLine();
                    stack.push(url);
                    System.out.println("Visited: " + url);
                    break;

                case 2:
                    if (stack.size() > 1) {
                        stack.pop();
                        System.out.println("Back to previous URL: " + stack.peek());
                    } else if (stack.size() == 1) {
                        stack.pop();
                        System.out.println("No more previous URLs. History is empty.");
                    } else {
                        System.out.println("No history available!");
                    }
                    break;

                case 3:
                    if (!stack.isEmpty()) {
                        System.out.println("Current URL: " + stack.peek());
                    } else {
                        System.out.println("No URL visited yet.");
                    }
                    break;

                case 4:
                    if (!stack.isEmpty()) {
                        System.out.println("History: " + stack);
                    } else {
                        System.out.println("History is empty.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting the mini browser. Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
