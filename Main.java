import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();

            try {
                int value = Integer.parseInt(line);
                if (value > 0) {
                    return value;
                }
                System.out.println("Please enter a number greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static List<Integer> readReferenceString(Scanner input, int numberOfPages) {
        while (true) {
            System.out.println("Enter " + numberOfPages
                    + " page numbers, separated by spaces or commas:");
            String line = input.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("Reference string cannot be empty.");
                continue;
            }

            String[] values = line.split("[\\s,]+");

            if (values.length != numberOfPages) {
                System.out.println("Please enter exactly " + numberOfPages
                        + " page numbers.");
                continue;
            }

            try {
                List<Integer> pages = new ArrayList<Integer>();
                for (String value : values) {
                    int page = Integer.parseInt(value);
                    if (page < 0) {
                        throw new NumberFormatException();
                    }
                    pages.add(page);
                }
                return pages;
            } catch (NumberFormatException e) {
                System.out.println("Use non-negative whole numbers only.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("==============================================");
            System.out.println("          PAGE REPLACEMENT SIMULATOR");
            System.out.println("==============================================");
            System.out.println("[1] FIFO - First In First Out");
            System.out.println("[2] Optimal Page Replacement");
            System.out.println("[3] LRU - Least Recently Used");
            System.out.println("[4] Exit");
            System.out.println("==============================================");

            int choice = readPositiveInt(input, "Select an option (1-4): ");

            if (choice < 1 || choice > 4) {
                System.out.println("Please select only options 1 to 4.");
                continue;
            }

            if (choice == 4) {
                System.out.println("Program terminated. Thank you!");
                break;
            }

            int numberOfFrames = readPositiveInt(input, "Enter number of frames: ");
            int numberOfPages = readPositiveInt(input, "Enter number of pages: ");
            List<Integer> referenceString =
                    readReferenceString(input, numberOfPages);

            System.out.println();
            System.out.println("============== RESULTS ==============");

            try {
                switch (choice) {
                    case 1:
                        FIFO.run(referenceString, numberOfFrames);
                        break;
                    case 2:
                        OptimalPageReplacement.run(referenceString, numberOfFrames);
                        break;
                    case 3:
                        LRU.run(referenceString, numberOfFrames);
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
            System.out.println("Returning to main menu...");
        }

        input.close();
    }
}
