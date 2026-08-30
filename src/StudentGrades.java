import java.util.Scanner;

public class StudentGrades {

    public static double calculateAverage(int[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Error: Scores array cannot be empty.");
        }

        double sum = 0;
        for (int score : scores) {
            if (score < 0 || score > 100) {
                throw new IllegalArgumentException("Error: Score cannot be greater than 100.");
            }
            sum += score;
        }

        double average = sum / scores.length;

        if (average < 40) {
            throw new FailedSignificantlyException("Student average is " + average + ", which is a significant failure.");
        }

        return average;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter scores (comma-separated): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                calculateAverage(new int[0]);
                return;
            }


            String[] parts = input.split(",");
            int[] scores = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                scores[i] = Integer.parseInt(parts[i].trim());
            }

            double avg = calculateAverage(scores);
            System.out.println("Average score: " + avg);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());

        } finally {
            scanner.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}
