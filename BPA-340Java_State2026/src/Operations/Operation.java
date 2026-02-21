package Operations;

// Abstract class for subclasses to use for readability and functionality
public abstract class Operation {
    // Instance Variables
    protected int max, number1, number2;
    protected String operation;

    public Operation (int max)
    {
        this.max = max;

        // Generate random values respective to the maximum value the user set
        this.number1 = (int) (Math.random() * max);
        this.number2 = (int) (Math.random() * max);
    }

    // An abstract method for subclasses that extend this abstract class
    public abstract int answer();

    /**
     * @return the symbol respective to the operation
     */
    public String getOperation() {
        return operation;
    }

    /**
     * @return a formatted string of the problem
     */
    public String toString() {
        return String.format("%d %s %d = ", number1, operation, number2);
    }
}
