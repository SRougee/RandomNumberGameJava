package com.mycompany.friday_project;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class RandomGuess10 {
    public static void main(String[] args) {
        int randomNumber = 1 + (int) (Math.random() * 10);
        ArrayList<Integer> guesses = new ArrayList<>();
        int guess = -1;

        while (guess != randomNumber) {
            try {
                String input = JOptionPane.showInputDialog("Guess a number (1–10):");
                guess = Integer.parseInt(input);
                guesses.add(guess);

                if (guess == randomNumber) {
                    JOptionPane.showMessageDialog(null, "Correct! Attempts: " + guesses.size() +
                            "\nYour guesses: " + guesses);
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
