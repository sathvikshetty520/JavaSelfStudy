import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.print("Enter your birthdate (dd-MM-yyyy): ");
        String input = scanner.nextLine();

        // Parse input
        LocalDate birthDate = LocalDate.parse(input, formatter);
        LocalDate today = LocalDate.now();

        // Calculate age
        int age = Period.between(birthDate, today).getYears();

        // Calculate next birthday
        LocalDate nextBirthday = birthDate.withYear(today.getYear());
        if (!nextBirthday.isAfter(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        long daysUntil = ChronoUnit.DAYS.between(today, nextBirthday);

        // Day of week born
        DayOfWeek dayBorn = birthDate.getDayOfWeek();

        // Display results
        System.out.println("\n--- Results ---");
        System.out.println("Birthdate: " + birthDate.format(formatter));
        System.out.println("Current age: " + age);
        System.out.println("Days until next birthday: " + daysUntil);
        System.out.println("Day of the week you were born: " + dayBorn);
    }
}