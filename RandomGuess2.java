package com.mycompany.friday_project;
import javax.swing.JOptionPane;
public class RandomGuess2 {
    public static void main(String[] args) {
        // Ask the user to enter a guess
        String input = JOptionPane.showInputDialog("Enter your guess (1–10):");
        int guess = Integer.parseInt(input);

        // Generate random number
        int randomNumber = 1 + (int) (Math.random() * 10);

        // Check guess
        if (guess == randomNumber) {
            JOptionPane.showMessageDialog(null, "Correct! The number was " + randomNumber);
        } else if (guess > randomNumber) {
            JOptionPane.showMessageDialog(null, "Too high! The number was " + randomNumber);
        } else {
            JOptionPane.showMessageDialog(null, "Too low! The number was " + randomNumber);
        }
    }
}
