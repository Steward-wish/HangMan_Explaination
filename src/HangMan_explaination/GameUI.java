package HangMan_explaination;
import java.util.ArrayList;
import java.util.Scanner;

// Purpose: Handles user interaction (input/output) for Hangman.
// Connects to: GameLogic to show state/results, HangmanBasic to run flow.
public class GameUI {
    private final Scanner scanner = new Scanner(System.in);

    // Purpose: Displays welcome message at game start.
    public void displayWelcome() {
        System.out.println("===== Welcome to Hangman game! =====");
        System.out.println("------------------------------------");
    }

    // Purpose: Shows current game state using GameLogic data.
    public void displayGameState(GameLogic game) {
        drawHangman(game.getIncorrectGuesses());
        System.out.println("Word: " + game.getDisplayWord());
        System.out.println("Incorrect Guesses: " + game.getIncorrectGuesses() + "/" + game.getMaxIncorrectGuesses());
        System.out.println("Used Letters: " + formatGuessedLetters(game.getGuessedLetters()));
        System.out.println("------------------------------------");
    }

    // Purpose: Gets a valid letter guess from user.
    public char getGuessFromUser() {
        System.out.print("Guess a letter: ");
        String input = scanner.nextLine().toUpperCase();

        while (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            System.out.print("In valid input. Guess a letter: ");
            input = scanner.nextLine().toUpperCase();
        }
        return input.charAt(0);
    }

    // Purpose: Displays final result (win/lose) using GameLogic.
    public void displayResult(GameLogic game) {
        System.out.println("===== Game Over! =====");
        if (game.isWon()) {
            System.out.println("Congratulations, you have WON!");
        } else {
            System.out.println("Sorry, you have LOST!");
            System.out.println("The word was: " + game.getHiddenWord());
            drawHangman(game.getIncorrectGuesses());
        }
    }

    // Purpose: Formats guessed letters into readable string.
    private String formatGuessedLetters(ArrayList<Character> letters) {
        if (letters.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < letters.size(); i++) {
            sb.append(letters.get(i));
            if (i < letters.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }

    // Purpose: Draws hangman figure based on incorrect guesses.
    private void drawHangman(int stage) {
        String[] hangmanStages = {
                "+---+\n|   |\n|\n|\n|\n|\n=======\n",
                "+---+\n|   |\n|   O\n|\n|\n|\n=======\n",
                "+---+\n|   |\n|   O\n|   |\n|\n|\n=======\n",
                "+---+\n|   |\n|   O\n|  /|\n|\n|\n=======\n",
                "+---+\n|   |\n|   O\n|  /|\\\n|\n|\n=======\n",
                "+---+\n|   |\n|   O\n|  /|\\\n|  /\n|\n=======\n",
                "+---+\n|   |\n|   O\n|  /|\\\n|  / \\\n|\n=======\n"
        };
        System.out.print(hangmanStages[stage]);
    }
}