public class Uc2 {
    public static void main(String[] args) {
        // Check if at least one argument was provided
        if (args.length > 0) {
            // UC2: Access the first argument using index 0
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            // Default value to prevent ArrayIndexOutOfBoundsException
            System.out.println("Hello, World!");
        }
    }
}