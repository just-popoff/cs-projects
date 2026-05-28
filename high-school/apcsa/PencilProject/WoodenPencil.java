/* Project: Pencil Project 
 * Date: 8/21/2019
 * Author: Justin Popoff
 * Period: 4
 * How to Start the Project: Run the PencilRunner main */ 
public class WoodenPencil
{
    private double length;
    private boolean isSharp;
    private int numLinesWritten;
    
    // constructors
    public WoodenPencil(double len, boolean isShrp, int numLW)
    {
        length = len;
        isSharp = isShrp;
        numLinesWritten = numLW;
    }
    
    public WoodenPencil()
    {  
        length = 8.5;
        isSharp = false;
        numLinesWritten = 0;
    }
    
    // methods
    
    // defines the toString for whenever the pencil is eiter sharp or dull
    public String toString()
    {
        if (isSharp)
        {
            return "A sharp " + length + " inch long pencil.";
        } 
        else 
        {
            return "A dull " + length + " inch long pencil.";
        }
    }
    
    // sharpens the pencil
    public void sharpen()
    {  
        isSharp = true;
        length = length - 0.5;
        numLinesWritten = 0;
    }
    
    //writes a line for the pencil
    public void writeLine()
    {
        numLinesWritten++;
        if (numLinesWritten > 3)
        {
            isSharp = false;
        }
    }
    
    public boolean equals(WoodenPencil p)
    {
        return true;
   
    }
    
    public double getLength()
    {
        return length;
    }
    
    public boolean isSharp()
    {
        if(isSharp)
        {
            return true;
        }
        return false;
    }
}      