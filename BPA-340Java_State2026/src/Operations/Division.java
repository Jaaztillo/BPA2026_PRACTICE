package Operations;

// Inheritance Class of Operation | Division
public class Division extends Operation {

    public Division (int max) {
        super(max);

        // Ensure Denominator is greater than 0
        while (number2 <= 0) {
            number2 = (int) (Math.random() * max);
        }

        this.operation = "/";
    }

    /**
     * @return the answer of the problem based on the operation
     */
    public int answer () {
        return number1 / number2;
    }

    /**
     * @return the remainder of the problem because this operation is for division
     */
    public int remainder () {
        return number1 % number2;
    }
}
