package com.mycompany.friday_project;
import javax.swing.JOptionPane;
import java.util.ArrayList;

// Renamed to avoid conflicts with Task 9
class BasicGame12 {
    protected int randomNumber;

    BasicGame12() {
        randomNumber = 1 + (int) (Math.random() * 10);
    }

    boolean checkGuess(int guess) {
        return guess == randomNumber;
    }
}

// Renamed to avoid conflicts with Task 9
class AdvancedGame12 extends BasicGame12 {
    protected ArrayList<Integer> guesses;
    protected int attempts;

    AdvancedGame12() {
        super();
        guesses = new ArrayList<>();
        attempts = 0;
    }

    String giveHint(int guess) {
        attempts++;
        guesses.add(guess);
        if (guess > randomNumber) return "Too high!";
        else if (guess < randomNumber) return "Too low!";
        else return "Correct!";
    }
}

// Renamed to avoid conflict with Task 5/6
class Player12 {
    String name;
    int totalAttempts;

    Player12(String name) {
        this.name = name;
        this.totalAttempts = 0;
    }

    String getFormattedName() {
        // Show uppercase + length
        return name.toUpperCase() + " (Length: " + name.length() + ")";
    }

    void addAttempts(int attempts) {
        totalAttempts += attempts;
    }
}

public class RandomGuess12 {
    public static void main(String[] args) {
        // Ask player name
        String playerName = JOptionPane.showInputDialog("Enter your name:");
        Player12 player = new Player12(playerName);

        // Store guesses across rounds (2D list)
        int rounds = 3;
        ArrayList<ArrayList<Integer>> allRounds = new ArrayList<>();

        for (int r = 0; r < rounds; r++) {
            AdvancedGame12 game = new AdvancedGame12();
            int guess = -1;

            JOptionPane.showMessageDialog(null,
                    "🎮 Round " + (r + 1) + " begins!\n" + player.getFormattedName(),
                    "Round " + (r + 1),
                    JOptionPane.INFORMATION_MESSAGE);

            while (!game.checkGuess(guess)) {
                try {
                    String input = JOptionPane.showInputDialog(null,
                            player.getFormattedName() + ", guess a number (1–10):",
                            "Guessing Game",
                            JOptionPane.QUESTION_MESSAGE);

                    guess = Integer.parseInt(input);

                    String hint = game.giveHint(guess);
                    if (hint.equals("Correct!")) {
                        player.addAttempts(game.attempts);

                        // Save round guesses
                        allRounds.add(new ArrayList<>(game.guesses));

                        // Build result with StringBuilder
                        StringBuilder sb = new StringBuilder();
                        sb.append("🎉 Well done, ").append(player.getFormattedName()).append("!\n")
                          .append("You guessed correctly in ").append(game.attempts).append(" attempts.\n")
                          .append("Your guesses: ").append(game.guesses);

                        JOptionPane.showMessageDialog(null, sb.toString(),
                                "Round " + (r + 1) + " Complete",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, hint, "Hint", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                            "❌ Invalid input. Please enter a number.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // Show summary after all rounds
        StringBuilder summary = new StringBuilder("📊 Final Results for " + player.getFormattedName() + ":\n");
        for (int i = 0; i < allRounds.size(); i++) {
            summary.append("Round ").append(i + 1).append(": ")
                   .append(allRounds.get(i)).append("\n");
        }
        summary.append("Total Attempts Across All Rounds: ").append(player.totalAttempts);

        JOptionPane.showMessageDialog(null, summary.toString(),
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
