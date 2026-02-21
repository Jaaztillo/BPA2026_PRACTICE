package Operations;

// Inheritance Class of Operation | Addition
public class Addition extends Operation {
    public Addition (int max) {
        super(max);
        this.operation = "+";
    }

    /**
     * @return the answer of the problem based on the operation
     */
    public int answer () {
        return number1 + number2;
    }
}
