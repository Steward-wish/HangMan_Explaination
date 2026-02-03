package HangMan_explaination;
import java.util.Random;

// Purpose: Provides words for Hangman game.
// Connects to: HangmanBasic to supply random word for GameLogic.
public class WordLoader {
    private static final String[] WORDS = {
            "HAIYAA", "JAVA", "WAHAHA", "WALLAWE", "HANGMAN"
    };
    private final Random random = new Random();

    // Purpose: Selects and returns a random word from list.
    public String selectRandomWord() {
        return WORDS[random.nextInt(WORDS.length)];
    }
}