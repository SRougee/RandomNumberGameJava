package com.mycompany.friday_project;
import javax.swing.JOptionPane;

class Player {
    String name;
    int attempts;

    Player(String name) {
        this.name = name;
        this.attempts = 0;
    }

    void incrementAttempts() {
        attempts++;
    }
}

public class RandomGuess5 {
    public static void main(String[] args) {
        // Get player name
        String playerName = JOptionPane.showInputDialog("Enter your name:");
        Player player = new Player(playerName);

        int randomNumber = 1 + (int) (Math.random() * 10);
        int guess = -1;

        while (guess != randomNumber) {
            try {
                String input = JOptionPane.showInputDialog(player.name + ", guess a number (1–10):");
                guess = Integer.parseInt(input);
                player.incrementAttempts();

                if (guess == randomNumber) {
                    JOptionPane.showMessageDialog(null, "Correct " + player.name + "! You won in " + player.attempts + " attempts.");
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

