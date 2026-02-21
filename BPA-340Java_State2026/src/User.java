public class User {
    // Instant Variables
    private final int required_amount;
    private final int max;

    private final String name;

    private int correct  = 0;
    private int total    = 0;

    /**
     * @param name (User's name)
     * @param required_amount (Amount of problems user will have to get right to end their session)
     * @param max (Max number the users questions will go up to)
     */
    public User(String name, int required_amount, int max) {
        this.name = name;

        this.required_amount = required_amount;
        this.max = max;
    }

    /**
     * update the correct amount of problems the user has gotten
     */
    public void addCorrect () {correct += 1;}

    /**
     * update the total amount of problems the user has done
     */
    public void addTotal () {total += 1;}

    /**
     * @return users name
     */
    public String getName () {return name;}

    /**
     * @return the maximum value that can be in the users problems
     */
    public int getMax () {return max;}

    /**
     * @return the required amount of correct answers the user needs to end the session
     */
    public int getRequired () {return required_amount;}

    /**
     * @return the correct amount of problems the user has answered
     */
    public int getCorrect () {return correct;}

    /**
     * @return the incorrect amount of problems the user answered
     */
    public int getIncorrect () {return total - correct;}

    /**
     * @return the total amount of problems the user has done
     */
    public int getTotal () {return total;}

    /**
     * @return the accuracy the user had respective to the correct amount of problems they did to the total amount of problems they had
     */
    public double getAccuracy () {return ((double) correct / (double) total) * 100;}
}
