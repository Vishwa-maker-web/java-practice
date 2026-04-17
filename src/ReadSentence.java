import java.util.Scanner;

public class ReadSentence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a sentence");
        String sentence = scanner.nextLine();

        String[] words = sentence.trim().split("\\s+");


        if (words.length < 10) {
            System.out.println("The sentence must contain at least 10 words. You entered " + words.length + " words.");
        } else {
            System.out.println("You entered: " + sentence);
            System.out.println("Total number of words: " + words.length);
        }

        scanner.close();
    }
}
