import java.util.Scanner;
import java.util.Random;

public class HangmanGame {

    static Scanner input = new Scanner(System.in);

    static Random random = new Random();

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

        while (replay.equals("y")) {

            String difficulty = chooseDifficulty();

            String category = chooseCategory();
            
            String word = getRandomWord(category);

            int maxMistakes;

            if (difficulty.equals("easy")) {

                maxMistakes = 6;

            } else if (difficulty.equals("medium")) {

                maxMistakes = 5;

            } else {

                maxMistakes = 4;
            }

            char[] guessedWord = new char[word.length()];

            for (int i = 0; i < guessedWord.length; i++) {

                guessedWord[i] = '_';
            }

            String usedLetters = "";

            int mistakes = 0;

            boolean won = false;

            System.out.println("\nCategory:  " + category);
            System.out.println("Difficulty:  " + difficulty);
            System.out.println("You have " + maxMistakes
                    + " incorrect guesses.");

            while (mistakes < maxMistakes && !won) {

                int stage = (int) Math.ceil(
                        (double) mistakes * 6 / maxMistakes
                );

                System.out.println("\n" + hangman[stage]);

                System.out.print("\nWord:  ");

                for (char letter :  guessedWord) {

                    System.out.print(letter + " ");
                }

                System.out.println("\nUsed letters:  " + usedLetters);

                System.out.println("Mistakes:  " + mistakes
                        + "/" + maxMistakes);

                System.out.print("Enter a letter:  ");

                String guessInput = input.nextLine().toLowerCase();

                if (guessInput.length() != 1 ||
                        !Character.isLetter(guessInput.charAt(0))) {

                    System.out.println(
                            "Invalid input! Enter one letter only."
                    );

                    continue;
                }

                char guess = guessInput.charAt(0);

                if (usedLetters.indexOf(guess) != -1) {

                    System.out.println(
                            "You already guessed that letter!"
                    );

                    continue;
                }

                usedLetters += guess;

                boolean correct = false;

                for (int i = 0; i < word.length(); i++) {

                    if (word.charAt(i) == guess) {

                        guessedWord[i] = guess;

                        correct = true;
                    }
                }

                if (correct) {

                    System.out.println("Correct guess!");

                } else {

                    mistakes++;

                    System.out.println(
                            "Wrong guess! The hangman builds."
                    );
                }

                won = true;

                for (char letter :  guessedWord) {

                    if (letter == '_') {

                        won = false;

                        break;
                    }
                }
            }

            int finalStage = (int) Math.ceil(
                    (double) mistakes * 6 / maxMistakes
            );

            System.out.println("\n" + hangman[finalStage]);

            if (won) {

                System.out.println("\nCONGRATULATIONS!");
                System.out.println("You guessed the word!");
                System.out.println("The word was:  " + word);

            } else {

                System.out.println("\nGAME OVER!");
                System.out.println("You ran out of guesses.");
                System.out.println("The word was:  " + word);
            }

            System.out.print(
                    "\nWould you like to play again? (y/n):  "
            );

            replay = input.nextLine().toLowerCase();

            while (!replay.equals("y") && !replay.equals("n")) {

                System.out.print(
                        "Invalid choice. Enter y or n:  "
                );

                replay = input.nextLine().toLowerCase();
            }
        }

        System.out.println("\nThank you for playing Hangman!");
        System.out.println("Game ended.");

        input.close();
    }

    public static String chooseDifficulty() {

        String difficulty;

        while (true) {

            System.out.println("\nChoose your difficulty: ");
            System.out.println("Easy");
            System.out.println("Medium");
            System.out.println("Hard");

            System.out.print("Enter difficulty:  ");

            difficulty = input.nextLine().toLowerCase();

            if (difficulty.equals("easy") ||
                    difficulty.equals("medium") ||
                    difficulty.equals("hard")) {

                return difficulty;
            }

            System.out.println("Invalid difficulty. Try again.");
        }
    }

    public static String chooseCategory() {

        String category;

        while (true) {

            System.out.println("\nChoose a category: ");
            System.out.println("Objects");
            System.out.println("Pets");
            System.out.println("Food");

            System.out.print("Enter category:  ");

            category = input.nextLine().toLowerCase();

            if (category.equals("objects") ||
                    category.equals("pets") ||
                    category.equals("food")) {

                return category;
            }

            System.out.println("Invalid category. Try again.");
        }
    }

    public static String getRandomWord(String category) {

        String[] words;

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

        int index = random.nextInt(words.length);

        return words[index];
    }
}

