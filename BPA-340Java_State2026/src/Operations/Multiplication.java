package Operations;

// Inheritance Class of Operation | Multiplication
public class Multiplication extends Operation {

    public Multiplication (int max) {
        super(max);
        this.operation = "*";
    }

    /**
     * @return the answer of the problem based on the operation
     */
    public int answer () {
        return number1 * number2;
    }
}
