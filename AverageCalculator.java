public class AverageCalculator {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int num : numbers) {
            sum += num;
        }
        //double average = (double) sum / (numbers.length - 1); // Logical formula
        double average = (double) sum / numbers.length; // Correct formula
        System.out.println("Average: " + average);
    }
}