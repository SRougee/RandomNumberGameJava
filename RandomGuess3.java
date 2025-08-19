package com.mycompany.friday_project;
import javax.swing.JOptionPane;
public class RandomGuess3 {
    public static void main(String[] args) {
        int randomNumber = 1 + (int) (Math.random() * 10);
        int guess = 0;
        int attempts = 0;

        // Keep asking until correct guess
        while (guess != randomNumber) {
            String input = JOptionPane.showInputDialog("Guess a number (1–10):");
            guess = Integer.parseInt(input);
            attempts++;

            if (guess == randomNumber) {
                JOptionPane.showMessageDialog(null, "Correct! It took you " + attempts + " attempts.");
            } else if (guess > randomNumber) {
                JOptionPane.showMessageDialog(null, "Too high! Try again.");
            } else {
                JOptionPane.showMessageDialog(null, "Too low! Try again.");
            }
        }
    }
}
