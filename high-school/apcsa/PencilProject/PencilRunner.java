/* Project Title: Pencil Project 
 * Date: 8/21/2019
 * Author: Justin Popoff
 * Period: 4
 * How to Stat the Project: Run the PencilRunner main */
public class PencilRunner
{
    
    //methods
    public static void main(String[] args)
    {
        WoodenPencil red = new WoodenPencil(7.5, true, 2);
        WoodenPencil blue = new WoodenPencil(6.5, false, 0);
        WoodenPencil yellow = new WoodenPencil();
        
        System.out.println("Should be: A sharp 7.5 inch pencil.");
        System.out.println("is: " + red.toString());
        System.out.println("Should be: A dull 6.5 inch pencil.");
        System.out.println("is: " + blue.toString());
        System.out.println("Should be: A dull 8.5 inch pencil.");
        System.out.println("is: " + yellow.toString());
        System.out.println("________________________________________________________");
        
        red.writeLine();
        red.writeLine();
        System.out.println("Should be: A dull 7.5 inch long pencil.");
        System.out.println("is: " + red);
        
        red.sharpen();
        System.out.println("Should be: A Sharp 7.0 inch long pencil.");
        System.out.println("is: " + red);
        System.out.println("________________________________________________________");
        
        blue.sharpen();
        System.out.println("Should be: A sharp 6.0 inch long pencil.");
        System.out.println("is: " + blue);
        
        blue.writeLine();
        blue.writeLine();
        blue.writeLine();
        blue.writeLine();
        System.out.println("Should be: A dull 6.0 inch long pencil.");
        System.out.println("is: " + blue);
        
        blue.sharpen();
        System.out.println("Should be: A sharp 5.5 inch long pencil.");
        System.out.println("is: " + blue);
        System.out.println("________________________________________________________");
        
        yellow.sharpen();
        System.out.println("Should be: A sharp 8.0 inch long pencil");
        System.out.println("is: " + yellow);
        
        yellow.writeLine();
        yellow.writeLine();
        yellow.writeLine();
        yellow.writeLine();
        System.out.println("Should be: A dull 8.0 inch long pencil");
        System.out.println("is: " + yellow);
        
        yellow.sharpen();
        System.out.println("Should be: A sharp 7.5 inch long pencil");
        System.out.println("is: " + yellow);
        System.out.println("________________________________________________________");
    }
}