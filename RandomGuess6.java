package com.mycompany.friday_project;
import javax.swing.JOptionPane;

class Player6 {
    String name;
    int attempts;

    Player6(String name) {
        this.name = name;
        this.attempts = 0;
    }

    void incrementAttempts() {
        attempts++;
    }

    String getFormattedName() {
        // Example: uppercase name and also show name length
        return name.toUpperCase() + " (Length: " + name.length() + ")";
    }
}

public class RandomGuess6 {
    public static void main(String[] args) {
        String playerName = JOptionPane.showInputDialog("Enter your name:");
        Player6 player = new Player6(playerName);

        int randomNumber = 1 + (int) (Math.random() * 10);
        int guess = -1;

        while (guess != randomNumber) {
            try {
                String input = JOptionPane.showInputDialog(player.getFormattedName() + ", guess a number (1–10):");
                guess = Integer.parseInt(input);
                player.incrementAttempts();

                if (guess == randomNumber) {
                    JOptionPane.showMessageDialog(null, "Correct " + player.getFormattedName() +
                            "! You won in " + player.attempts + " attempts.");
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

