// I/O Imports
import java.util.InputMismatchException;
import java.util.Scanner;

// Import Operation Classes
import Operations.*;

public class Main {
    // Global user input
    private final static Scanner input = new Scanner(System.in);

    /**
     * Main Method To Run Program
     * @param args (Arguments given through the command prompt)
     */
    public static void main (String[] args) {
        // Get User Data
        User user = userPrompt();

        // Run Menu Logic
        menu(user);
    }

    /**
     * Catches invalid I/O input with a try and catch statement
     */
    public static int catchInvalidInput () {
        int valid_integer = -1;

        // Try-Catch Statement to check for an I/O input error
        try {
            // Try to get the input as an integer
            valid_integer = input.nextInt();
            input.nextLine();

        } catch (InputMismatchException e){
            // Tell user their input is invalid
            System.out.println("Invalid Input!");

            // Clear last input
            input.nextLine();
        }

        // Send valid I/O input
        return valid_integer;
    }

    /**
     * Make's sure it's a valid I/O input and that it's between the range of 1-5 for the menu
     */
    public static int checkIntegerInput () {
        int valid_input = 0;

        // Loop until the input is valid for the menu
        while (true) {
            // Check if the input is I/O valid first
            valid_input = catchInvalidInput();

            // Check if the input is menu range valid
            if (valid_input > 0 && valid_input <= 5) {
                break;
            } else {
                // Tell user to please enter a valid input
                System.out.println("Please enter a valid input between 1 and 5");
            }
        }

        // Return input for the menu logic
        return valid_input;
    }

    /**
     * Displays the menu on the terminal
     */
    public static void displayMenu() {
        // Menu String
        String menu =
                """
                
                Select practice mode:
                1) Addition
                2) Subtraction
                3) Multiplication
                4) Division
                5) Mixed (all operations)
                """;

        // Display to Terminal
        System.out.println(menu);
    }

    /**
     * Gets the operation based on the respective choice
     * @param choice Users choice respectively on the menu
     * @param user User object
     * @return an operation for the session based on the choice
     */
    public static Operation getOperation (int choice, User user) {
        return switch (choice) {
            case 1 -> new Addition(user.getMax());
            case 2 -> new Subtraction(user.getMax());
            case 3 -> new Multiplication(user.getMax());
            case 4 -> new Division(user.getMax());
            case 5 -> getOperation((int) (Math.random() * 4 + 1), user); // Recursion to get a random operation
            default -> null;
        };
    }

    /**
     * Displays the result from the test to the terminal
     * @param user User object
     */
    public static void endResults (User user) {
        System.out.printf(
                        """
                        
                        Session Summary for %s
                        Total Problems      | %d
                        Correct Answers     | %d
                        Incorrect Answers   | %d
                        Accuracy            | %.2f%%
                        """
                        ,user.getName(), user.getTotal(), user.getCorrect(),
                        user.getIncorrect(), user.getAccuracy());
    }

    /**
     * Handles the session logic from the input based on the operation type to when it should end
     * @param choice Users choice respectively on the menu
     * @param user User object
     */
    public static void session (int choice, User user) {
        while (user.getCorrect() < user.getRequired()) {
            // Get operation respective to the choice
            Operation operation = getOperation(choice, user);

            assert operation != null;

            int user_answer;
            int user_remainder;

            // Display the problem
            System.out.print(operation);

            // Handle Invalid Input
            do user_answer = catchInvalidInput(); while (user_answer == -1);

            // Add to total question taken no matter the operation or if it's right or wrong
            user.addTotal();

            // Logic for if the operation is a division operation
            if (operation instanceof Division) {
                // Get the remainder from the client
                System.out.print("Remainder: ");
                do user_remainder = catchInvalidInput(); while (user_remainder == -1);

                // Check if the answer and the remainder match up to the questions answer and remainder
                if (user_answer == operation.answer() && user_remainder == ((Division) operation).remainder()) {
                    // Add to correct amount of questions the user has
                    user.addCorrect();
                } else {
                    // Display the correct answer to the user
                    System.out.printf("Answer: %s %d | remainder:  %d\n",
                            operation, operation.answer(), ((Division) operation).remainder());
                }

                // Skip the next part of the loop
                continue;
            }

            // Check if the answer matches up to the questions answer
            if (user_answer == operation.answer()) {
                // Add to correct amount of questions the user has
                user.addCorrect();
            } else {
                // Display the correct answer to the user
                System.out.printf("Answer: %s %d\n",
                        operation, operation.answer());
            }
        }

        endResults(user);
    }

    /**
     * Displays the menu and starts a session with the respective user
     * @param user User object
     */
    public static void menu (User user) {
        int choice = 0;

        // Display Menu
        displayMenu();

        // Handle Invalid Input
        choice = checkIntegerInput();

        // Start session with dedicated user
        session(choice, user);
    }

    /**
     * Prompt User for their name and other questions to get data for the session and returns the user
     * @return new User Object with data gotten from the prompt
     */
    public static User userPrompt () {
        int highest_number, required_amount;
        String name;

        // Get Name
        System.out.print("Name: "); name = input.nextLine();

        // Get the highest number that will be in the problems
        System.out.print("Highest Number In Problems: "); highest_number = input.nextInt(); input.nextLine();

        // Get Required amount of correct answers until the session can end
        System.out.print("Required Correct Answers To End Session: "); required_amount = input.nextInt(); input.nextLine();

        // Return User object with respective data
        return new User(name, required_amount, highest_number);
    }
}
