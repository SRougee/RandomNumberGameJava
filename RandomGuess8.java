package com.mycompany.friday_project;
import javax.swing.JOptionPane;

public class RandomGuess8 {
    public static void main(String[] args) {
        int randomNumber = 1 + (int) (Math.random() * 10);
        int[] guesses = new int[20]; // limit guesses to 20 for simplicity
        int guess = -1, attempts = 0;

        while (guess != randomNumber && attempts < guesses.length) {
            try {
                String input = JOptionPane.showInputDialog("Guess a number (1–10):");
                guess = Integer.parseInt(input);
                guesses[attempts] = guess;
                attempts++;

                if (guess == randomNumber) {
                    String history = "";
                    for (int i = 0; i < attempts; i++) {
                        history += guesses[i] + (i < attempts - 1 ? ", " : "");
                    }
                    JOptionPane.showMessageDialog(null, "Correct! You guessed in " + attempts +
                            " attempts.\nYour guesses: " + history);
                } else if (guess > randomNumber) {
                    JOptionPane.showMessageDialog(null, "Too high! Try again.");
                } else {
                    JOptionPane.showMessageDialog(null, "Too low! Try again.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        }
    }
}

