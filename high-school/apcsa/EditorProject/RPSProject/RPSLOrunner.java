import java.util.Scanner;
public class RPSLOrunner
{
    public static void main(String[] args)
    {
        Scanner user = new Scanner(System.in);
        int winTot = 0;
        int lossTot = 0;
        int tieTot = 0;
        
        while (true) // this loop runs multiple games
        {
            RPS Game = new RPS();
        
            System.out.println("------------------------------------------------");
            
            System.out.println("Enter R for Rock, P for Paper, L for Lizard, O for Spock or S for Scissors");
            
            while (true) // this loop makes sure the user enters R, P or S
            {
                String userGuess = user.next();
                userGuess = userGuess.toUpperCase();
            
                if (userGuess.equals("EXIT"))
                {
                    System.out.println("You won: " + winTot + " You lost: " + lossTot + " You tied: " + tieTot);
                    System.exit(0);
                    
                }
            
                if (userGuess.equals("R") || userGuess.equals("S") || userGuess.equals("P") || userGuess.equals("L") || userGuess.equals("O"))
                {
                    int result = Game.didUserWin(userGuess);
                    if (result == 0)
                    {
                        System.out.print("The Computer Chose " + Game.getcomPick());
                        System.out.println(", You WIN");
                        winTot++;
                        break;
                    }
                    else if (result == 1)
                    {
                        System.out.print("The Computer Chose " + Game.getcomPick());
                        System.out.println(", You Lose");
                        lossTot++;
                        break;
                    }    
                    else
                    {
                        System.out.print("The Computer Chose " + Game.getcomPick());
                        System.out.println(", its a Tie");
                        tieTot++;
                        break;
                    }
                }
                else
                {
                    System.out.println("Please enter R, P or S");
                }
            }   
        }        
    }
}