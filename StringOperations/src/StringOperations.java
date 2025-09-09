import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueProgram = true;

        while (continueProgram) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Extract Substring");
            System.out.println("2. Split a Sentence");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    
                    System.out.print("Enter a string: ");
                    String str = scanner.nextLine();
                    System.out.print("Enter the starting index: ");
                    int start = scanner.nextInt();
                    System.out.print("Enter the ending index: ");
                    int end = scanner.nextInt();

                    
                    if (start >= 0 && end <= str.length() && start < end) {
                        System.out.println("Extracted Substring: " + str.substring(start, end));
                    } else {
                        System.out.println("Invalid indices! Please ensure 0 <= start < end <= string length.");
                    }
                    break;

                case 2:
                    
                    System.out.print("Enter a sentence: ");
                    String sentence = scanner.nextLine();
                    String[] words = sentence.split("\\s+"); 
                    System.out.println("Words in the sentence:");
                    for (String word : words) {
                        System.out.println(word);
                    }
                    break;

                case 3:
                    
                    continueProgram = false;
                    System.out.println("Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        }

        scanner.close();
    }
}

