public class ReverseText {
    public static void main(String[] args) {
        // Large paragraph (repeated to ensure >200 chars)
        String paragraph = ("Java is a powerful programming language used across platforms for building robust applications. "
                + "It features strong typing, a vast standard library, and mature tooling for development, testing, and deployment. ")
                .repeat(5);

        // Approach 1: String concatenation
        long startString = System.nanoTime();
        String reversedWithString = "";
        for (int i = paragraph.length() - 1; i >= 0; i--) {
            reversedWithString += paragraph.charAt(i);
        }
        long durationString = System.nanoTime() - startString;
        System.out.println("String reversal time: " + durationString + " ns");

        // Approach 2: StringBuilder reverse()
        long startBuilder = System.nanoTime();
        String reversedWithBuilder = new StringBuilder(paragraph).reverse().toString();
        long durationBuilder = System.nanoTime() - startBuilder;
        System.out.println("StringBuilder reversal time: " + durationBuilder + " ns");

        // Sanity check
        System.out.println("Results match: " + reversedWithString.equals(reversedWithBuilder));
    }
}