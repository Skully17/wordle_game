import java.util.Scanner;

void main() {
    final int max_guesses = 5;
    final String[] dictionary = {"apple", "water", "bread", "dread", "hater", "black", "white", "green", "brown", "mouse"};

    int player_guesses = 0;
    char[] revealed = {'*', '*', '*', '*', '*'};
    boolean won = false;

    int word_index = (int) (Math.random() * dictionary.length);
    if (word_index >= dictionary.length) {
        System.err.println("Error: index out of range. Using last word");
        word_index = dictionary.length - 1;
    }
    String word_to_guess = dictionary[word_index];

    Scanner input_scanner = new Scanner(System.in);
    while (player_guesses < max_guesses && won == false) {
        System.out.println("Guess a word:");
        String guess = input_scanner.nextLine();
        if (guess.length() != 5) {
            System.out.println("Must enter a 5 letter word...");
            continue;
        }
        if (guess.equals(word_to_guess)) {
            won = true;
        }
        for (int index = 0; index < 5; index++) {
            char guessed_letter = guess.charAt(index);
            if (word_to_guess.charAt(index) == guessed_letter) {
                revealed[index] = guessed_letter;
            }
        }
        System.out.println("[" + revealed[0] + revealed[1] + revealed[2] + revealed[3] + revealed[4] + "]");
        player_guesses++;
    }
    if (won) {
        System.out.println("Winner!");
    } else {
        System.out.println("Loser!");
    }
}
