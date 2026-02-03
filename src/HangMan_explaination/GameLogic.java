package HangMan_explaination;
import java.util.ArrayList;

// Purpose: Core Hangman game logic. Tracks word, guesses, and win/loss state.
// Connects to: <GameUI for display>, <HangmanBasic for control.>
public class GameLogic {
    private static final int MAX_INCORRECT_GUESSES = 6;         // max wrong attempts
    private final String hiddenWord;                            // word to guess
    private String displayWord;                                 // underscores + revealed letters
    private final ArrayList<Character> guessedLetters;          // track guesses
    private int incorrectGuesses;                               // count wrong guesses

    public GameLogic(String word) {                             // initialize game state
        this.hiddenWord = word;
        this.displayWord = "_".repeat(word.length());
        this.guessedLetters = new ArrayList<>();
        this.incorrectGuesses = 0;
    }

    // Purpose: Process guessed letter, reveal if correct, count if wrong.
    public boolean guessLetter(char guess) {
        // Prevent duplicate guesses
        if (guessedLetters.contains(guess)) {
            return false;
        }
        guessedLetters.add(guess);

        boolean correct = false;
        StringBuilder newDisplay = new StringBuilder(displayWord);

        // Reveal all positions of the guessed letter
        for (int i = 0; i < hiddenWord.length(); i++) {
            if (hiddenWord.charAt(i) == guess) {
                newDisplay.setCharAt(i, guess);
                correct = true;
            }
        }

        displayWord = newDisplay.toString();

        // Count incorrect guess
        if (!correct) {
            incorrectGuesses++;
        }
        return correct;
    }

    public String getDisplayWord() { return displayWord; }
    public String getHiddenWord() { return hiddenWord; }

    // Purpose: Returns all guessed letters for tracking and display.
    public ArrayList<Character> getGuessedLetters() { return guessedLetters; }

    public int getIncorrectGuesses() { return incorrectGuesses; }
    public int getMaxIncorrectGuesses() { return MAX_INCORRECT_GUESSES; }

    public boolean isGameOver() { return isWon() || isLost(); }
    public boolean isWon() { return displayWord.equals(hiddenWord); }

    // Purpose: Checks if player lost by exceeding max incorrect guesses.
    public boolean isLost() { return incorrectGuesses >= MAX_INCORRECT_GUESSES; }
}