import java.util.List;
import java.util.ArrayList;

public class LineList
{
    private ArrayList<String>list;
    
    public LineList()
    {
        list = new ArrayList<String>(); 
    }
    
    public int Size()
    {
        return list.size();
    }
    
    public String get(int k)
    {
        return list.get(k);
    }
    
    public void add(String line)
    {
        list.add(line);
    }
    
    public String remove(int k)
    {
        return list.remove(k);
    }
    
    public void move(int index, int newIndex)
    {
        String temp = list.remove(index);
        list.add(newIndex, temp);
    }
    
    public void shuffle()
    {
        ArrayList<String>temp = new ArrayList<String>(0);
        int j = list.size();
        for(int i = 0; i < j; i ++)
        {
            temp.add(list.remove((int)(Math.random() * list.size())));
        }
        list = temp;
    }
}