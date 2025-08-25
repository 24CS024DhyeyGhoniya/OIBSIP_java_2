import java.util.*;

public class NumberGuessingGame{

    public static void main(String[] args) {
        
        Scanner inputReader = new Scanner(System.in);
        Random diceRoll = new Random();
        
       
        int playerScore = 0;
        int currentRound = 1;
        boolean keepPlaying = true;
        
       
        System.out.println("\n-----------------------------------");
        System.out.println("| NUMBER GUESSING GAME |");
        System.out.println("-----------------------------------\n");

        
        while (keepPlaying) {
            
            int secretNumber = diceRoll.nextInt(100) + 1;
            int attemptsLeft = 7;
            boolean correctGuess = false;
            
           
            System.out.println("\n* Round " + currentRound + " *");
            System.out.println("I'm thinking of a number between 1-100...");
            
            
            while (attemptsLeft > 0 && !correctGuess) {
                System.out.print("\nYour guess (" + attemptsLeft + " tries left): ");
                
               
                if (!inputReader.hasNextInt()) {
                    System.out.println("Oops! Please enter a real number.");
                    inputReader.next(); 
                    continue;
                }
                
                int playerGuess = inputReader.nextInt();
                
                
                if (playerGuess == secretNumber) {
                    correctGuess = true;
                    int roundPoints = attemptsLeft * 10;
                    playerScore += roundPoints;
                    System.out.println("\nNailed it! " + roundPoints + " points!");
                } else if (playerGuess < secretNumber) {
                    System.out.println("Too cold! Guess higher.");
                } else {
                    System.out.println("Too hot! Guess lower.");
                }
                
                attemptsLeft--;
            }
            
         
            if (!correctGuess) {
                System.out.println("\nTough luck! The number was " + secretNumber + ".");
            }
            
           
            System.out.print("\nWant another go? (y/n): ");
            String playAgain = inputReader.next().toLowerCase();
            
            
            if (playAgain.equals("y") || playAgain.equals("yes")) {
                currentRound++;
                System.out.println("\nStarting round " + currentRound + "...");
            } else {
                keepPlaying = false;
            }
        }
        
        
        System.out.println("\n****************************");
        System.out.println(" Final Score: " + playerScore + " points");
        System.out.println(" Thanks for playing!");
        System.out.println("****************************");
        
        inputReader.close();
    }
}
