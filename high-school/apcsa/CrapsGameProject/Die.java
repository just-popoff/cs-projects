/* 
 * Title: Craps Game Project
 * Author: Justin Popoff
 * Date:
 * Period: 4
 * How to start: 
 */

public class Die
{
    public double die;
    private double rollNum;
    private int numDots;
    
    public static void main(String[] args)
    {
        Die die = new Die();
        die.roll();
        System.out.println(die.getNumDots());
    }
    
    public void roll()
    {
        rollNum = (Math.random() * 6) + 1;
        numDots = (int)rollNum;
    }
    
    public int getNumDots()
    {
        return numDots;
    }
}