package com.mycompany.friday_project;
import javax.swing.JOptionPane;

public class RandomGuess7 {
    public static void main(String[] args) {
        String playerName = JOptionPane.showInputDialog("Enter your name:");
        int randomNumber = 1 + (int) (Math.random() * 10);
        int guess = -1;
        int attempts = 0;

        while (guess != randomNumber) {
            try {
                String input = JOptionPane.showInputDialog(playerName + ", guess a number (1–10):");
                guess = Integer.parseInt(input);
                attempts++;

                if (guess == randomNumber) {
                    // Use StringBuilder for dynamic message
                    StringBuilder sb = new StringBuilder();
                    sb.append("Congratulations ").append(playerName.toUpperCase())
                      .append("! You guessed correctly in ").append(attempts).append(" attempts.");
                    JOptionPane.showMessageDialog(null, sb.toString());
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
