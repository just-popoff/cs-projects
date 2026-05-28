public class Coin
{
    private int value;
    private String name;
    
    public Coin(int val, String _name)
    {
        value = val;
        name = _name;
    }
    public int getValue()
    {
        return value;
    }
    public String getName()
    {
        return name;
    }
    public String toString()
    {
        if(value==1)
        {
            return name + " " + value + " cent";
        } 
        else
        {
            return name + " " + value + " cents";
        }
    }
}