
import java.util.Scanner;
import java.util.Random;

public class HangmanGame {

    // Scanner reads user input
    static Scanner input = new Scanner(System.in);

    // Random selects a random word
    static Random random = new Random();

    // Different stages of the hangman drawing
    static String[] hangman = {

        " +---+\n     |\n     |\n     |\n    ===",

        " +---+\n O   |\n     |\n     |\n    ===",

        " +---+\n O   |\n |   |\n     |\n    ===",

        " +---+\n O   |\n/|   |\n     |\n    ===",

        " +---+\n O   |\n/|\\  |\n     |\n    ===",

        " +---+\n O   |\n/|\\  |\n/    |\n    ===",

        " +---+\n O   |\n/|\\  |\n/ \\  |\n    ==="
    };

    public static void main(String[] args) {

        String replay = "y";

        System.out.println("==============================");
        System.out.println("       WELCOME TO HANGMAN");
        System.out.println("==============================");

        // Main game replay loop
        while (replay.equals("y")) {

            // Select difficulty
            String difficulty = chooseDifficulty();

            // Select category
            String category = chooseCategory();

            // Select random word
            String word = getRandomWord(category);

            // Set maximum incorrect guesses
            int maxMistakes;

            if (difficulty.equals("easy")) {

                maxMistakes = 6;

            } else if (difficulty.equals("medium")) {

                maxMistakes = 5;

            } else {

                maxMistakes = 4;
            }

            // Create hidden word using underscores
            char[] guessedWord = new char[word.length()];

            for (int i = 0; i < guessedWord.length; i++) {

                guessedWord[i] = '_';
            }

            // Keep track of previously guessed letters
            String usedLetters = "";

            int mistakes = 0;

            boolean won = false;

            System.out.println("\nCategory: " + category);
            System.out.println("Difficulty: " + difficulty);
            System.out.println("You have " + maxMistakes
                    + " incorrect guesses.");

            // Main gameplay loop
            while (mistakes < maxMistakes && !won) {

                // Calculate hangman drawing stage
                int stage = (int) Math.ceil(
                        (double) mistakes * 6 / maxMistakes
                );

                // Display hangman
                System.out.println("\n" + hangman[stage]);

                // Display hidden word
                System.out.print("\nWord: ");

                for (char letter : guessedWord) {

                    System.out.print(letter + " ");
                }

                System.out.println("\nUsed letters: " + usedLetters);

                System.out.println("Mistakes: " + mistakes
                        + "/" + maxMistakes);

                System.out.print("Enter a letter: ");

                String guessInput = input.nextLine().toLowerCase();

                // Validate user input
                if (guessInput.length() != 1 ||
                        !Character.isLetter(guessInput.charAt(0))) {

                    System.out.println(
                            "Invalid input! Enter one letter only."
                    );

                    continue;
                }

                char guess = guessInput.charAt(0);

                // Check for repeated guesses
                if (usedLetters.indexOf(guess) != -1) {

                    System.out.println(
                            "You already guessed that letter!"
                    );

                    continue;
                }

                // Save guessed letter
                usedLetters += guess;

                boolean correct = false;

                // Check whether the letter exists in the word
                for (int i = 0; i < word.length(); i++) {

                    if (word.charAt(i) == guess) {

                        guessedWord[i] = guess;

                        correct = true;
                    }
                }

                // Determine whether guess was correct
                if (correct) {

                    System.out.println("Correct guess!");

                } else {

                    mistakes++;

                    System.out.println(
                            "Wrong guess! The hangman builds."
                    );
                }

                // Check if all letters have been guessed
                won = true;

                for (char letter : guessedWord) {

                    if (letter == '_') {

                        won = false;

                        break;
                    }
                }
            }

            // Display final hangman drawing
            int finalStage = (int) Math.ceil(
                    (double) mistakes * 6 / maxMistakes
            );

            System.out.println("\n" + hangman[finalStage]);

            // Display game result
            if (won) {

                System.out.println("\nCONGRATULATIONS!");
                System.out.println("You guessed the word!");
                System.out.println("The word was: " + word);

            } else {

                System.out.println("\nGAME OVER!");
                System.out.println("You ran out of guesses.");
                System.out.println("The word was: " + word);
            }

            // Ask player to replay
            System.out.print(
                    "\nWould you like to play again? (y/n): "
            );

            replay = input.nextLine().toLowerCase();

            // Validate replay choice
            while (!replay.equals("y") && !replay.equals("n")) {

                System.out.print(
                        "Invalid choice. Enter y or n: "
                );

                replay = input.nextLine().toLowerCase();
            }
        }

        // End program
        System.out.println("\nThank you for playing Hangman!");
        System.out.println("Game ended.");

        input.close();
    }

    // Method for choosing difficulty
    public static String chooseDifficulty() {

        String difficulty;

        while (true) {

            System.out.println("\nChoose your difficulty:");
            System.out.println("Easy");
            System.out.println("Medium");
            System.out.println("Hard");

            System.out.print("Enter difficulty: ");

            difficulty = input.nextLine().toLowerCase();

            if (difficulty.equals("easy") ||
                    difficulty.equals("medium") ||
                    difficulty.equals("hard")) {

                return difficulty;
            }

            System.out.println("Invalid difficulty. Try again.");
        }
    }

    // Method for choosing category
    public static String chooseCategory() {

        String category;

        while (true) {

            System.out.println("\nChoose a category:");
            System.out.println("Objects");
            System.out.println("Pets");
            System.out.println("Food");

            System.out.print("Enter category: ");

            category = input.nextLine().toLowerCase();

            if (category.equals("objects") ||
                    category.equals("pets") ||
                    category.equals("food")) {

                return category;
            }

            System.out.println("Invalid category. Try again.");
        }
    }

    // Method for selecting a random word
    public static String getRandomWord(String category) {

        String[] words;

        // Objects category
        if (category.equals("objects")) {

            words = new String[] {

                "computer",
                "backpack",
                "pencil",
                "telephone",
                "keyboard",
                "television",
                "notebook",
                "headphones"
            };

        // Pets category
        } else if (category.equals("pets")) {

            words = new String[] {

                "dog",
                "hamster",
                "parrot",
                "rabbit",
                "goldfish",
                "kitten",
                "puppy",
                "turtle"
            };

        // Food category
        } else {

            words = new String[] {

                "pizza",
                "hamburger",
                "sandwich",
                "pancake",
                "spaghetti",
                "chocolate",
                "popcorn",
                "strawberry"
            };
        }

        // Generate random array position
        int index = random.nextInt(words.length);

        // Return randomly selected word
        return words[index];
    }
}
