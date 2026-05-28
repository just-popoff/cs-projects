public class CookieOrder
{
    private String cVariety;
    private int cNumBoxes;
    
    public CookieOrder (String variety, int numBoxes)
    {
        cVariety = variety;
        cNumBoxes = numBoxes;
    }
    public String getVariety()
    {
        return cVariety;
    }
    public int getNumBoxes()
    {
        return cNumBoxes;
    }
}