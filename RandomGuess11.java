package com.mycompany.friday_project;
import javax.swing.JOptionPane;

public class RandomGuess11 {
    public static void main(String[] args) {
        int rounds = 3; // play 3 rounds
        int[][] guesses = new int[rounds][10]; // store up to 10 guesses per round

        for (int r = 0; r < rounds; r++) {
            int randomNumber = 1 + (int) (Math.random() * 10);
            int guess = -1, attempts = 0;

            JOptionPane.showMessageDialog(null, "Round " + (r + 1) + " begins!");

            while (guess != randomNumber && attempts < 10) {
                try {
                    String input = JOptionPane.showInputDialog("Round " + (r + 1) + ": Guess (1–10)");
                    guess = Integer.parseInt(input);
                    guesses[r][attempts] = guess;
                    attempts++;

                    if (guess == randomNumber) {
                        JOptionPane.showMessageDialog(null, "Correct! You won in " + attempts + " attempts.");
                    } else if (guess > randomNumber) {
                        JOptionPane.showMessageDialog(null, "Too high!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Too low!");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid input!");
                }
            }
        }
    }
}

