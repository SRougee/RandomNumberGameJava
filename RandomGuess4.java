package com.mycompany.friday_project;
import javax.swing.JOptionPane;
public class RandomGuess4 {
    public static void main(String[] args) {
        int randomNumber = 1 + (int) (Math.random() * 10);
        int guess = -1;
        int attempts = 0;

        while (guess != randomNumber) {
            try {
                String input = JOptionPane.showInputDialog("Guess a number (1–10):");
                guess = Integer.parseInt(input); // may throw NumberFormatException
                attempts++;

                if (guess == randomNumber) {
                    JOptionPane.showMessageDialog(null, "Correct! It took you " + attempts + " attempts.");
                } else if (guess > randomNumber) {
                    JOptionPane.showMessageDialog(null, "Too high! Try again.");
                } else {
                    JOptionPane.showMessageDialog(null, "Too low! Try again.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number between 1–10.");
            }
        }
    }
}

