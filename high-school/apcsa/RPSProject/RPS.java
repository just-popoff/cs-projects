public class RPS
{
    private enum pickType {ROCK, PAPER, SCISSORS};
    private pickType computerPick;
    
    public RPS()
    {
        double RPSvalue = Math.random();
        if(RPSvalue < 0.3333)
        {
            computerPick = pickType.ROCK;
        }
        else if(RPSvalue < 0.6666)
        {
            computerPick = pickType.PAPER;
        }
        else 
        {
            computerPick = pickType.SCISSORS;
        }
    }
    public String getcomPick()
    {
        switch(computerPick)
        {
            case ROCK:
                return "Rock";
            case PAPER:
                return "Paper";
            default:
                return "Scissors";
        }
    }
    public int didUserWin(String str)
    {
        switch(str)
        {
            case "R":
            switch(computerPick)
            {
                case ROCK:
                    return 2;
                case PAPER:
                    return 1;
                default:
                    return 0;
            }
            case "P":
            switch(computerPick)
            {
                case PAPER:
                    return 2;
                case SCISSORS:
                    return 1;
                default:
                    return 0;
            }
            default:
            switch(computerPick)
            {
                case SCISSORS:
                    return 2;
                case ROCK:
                    return 1;
                default:
                    return 0;
            }
        }
        
    }
}