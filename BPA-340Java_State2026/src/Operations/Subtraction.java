package Operations;

// Inheritance Class of Operation | Subtract
public class Subtraction extends Operation {
    public Subtraction (int max) {
        super(max);
        this.operation = "-";
    }

    /**
     * @return the answer of the problem based on the operation
     */
    public int answer () {
        return number1 - number2;
    }
}
