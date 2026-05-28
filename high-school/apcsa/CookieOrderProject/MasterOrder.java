import java.util.List;
import java.util.ArrayList;

public class MasterOrder
{
    private ArrayList<CookieOrder> orders;
    
    public MasterOrder()
    {     
        orders = new ArrayList<CookieOrder>(); 
    }
    
    public void addOrder(CookieOrder theOrder)
    {
        orders.add(theOrder);
    }
    
    public int getTotalBoxes()   // you implement this in (a) 
    {
        int count = 0;
        for(int i = 0; i < orders.size(); i++)
        {
            CookieOrder temp = orders.get(i);
            count += temp.getNumBoxes();
        }
        if(count == 0)
            return 0;
        return count;
    }
    
    public int removeVariety(String cookieVar)  // you implement this in (b)
    {
        int count = 0;
        for(int i = 0; i < orders.size(); i ++)
        {
            CookieOrder temp = orders.get(i);
            if(temp.getVariety().equals(cookieVar))
            {
                count += temp.getNumBoxes();
                orders.remove(i);
                i--;
            }
        }
        return count;
    }
    public String toString()
    {
        String strOut = "";
        for(int i = 0; i < orders.size(); i++)
        {
            strOut += orders.get(i).getVariety() + " " + orders.get(i).getNumBoxes() + " ";
        }
        return strOut;
    }
}