package com.mycompany.friday_project;
import javax.swing.JOptionPane;

class BasicGame {
    int randomNumber;

    BasicGame() {
        randomNumber = 1 + (int) (Math.random() * 10);
    }

    boolean checkGuess(int guess) {
        return guess == randomNumber;
    }
}

class AdvancedGame extends BasicGame {
    int attempts = 0;

    String giveHint(int guess) {
        attempts++;
        if (guess > randomNumber) return "Too high!";
        else if (guess < randomNumber) return "Too low!";
        else return "Correct!";
    }
}

public class RandomGuess9 {
    public static void main(String[] args) {
        AdvancedGame game = new AdvancedGame();
        int guess = -1;

        while (!game.checkGuess(guess)) {
            try {
                String input = JOptionPane.showInputDialog("Guess a number (1–10):");
                guess = Integer.parseInt(input);
                JOptionPane.showMessageDialog(null, game.giveHint(guess));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a number.");
            }
        }
        JOptionPane.showMessageDialog(null, "You won in " + game.attempts + " attempts!");
    }
}

