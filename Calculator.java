// public class calc{
// public static void main(String args[]){
// int x=10;int y=20;int z=x+y;System.out.println("sum is"+z);}}


public class Calculator {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 20;

        int sum = addNumbers(firstNumber, secondNumber);
        System.out.println("Sum is: " + sum);
        System.out.println("This is the modified version!");
        logMessage("Feature branch: Logging added!");
    }

    /**
     * Adds two integers and returns the result.
     *
     * @param a first integer
     * @param b second integer
     * @return sum of a and b
     */
    private static int addNumbers(int a, int b) {
        return a + b;
    }
    private static void logMessage(String msg) {
    System.out.println("[LOG] " + msg);
}
}