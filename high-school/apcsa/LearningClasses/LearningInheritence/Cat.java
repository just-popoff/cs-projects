/* Project: Learning Inheritence 
 * Author: Justin Popoff
 * Date: 9/3/19
 * Period: 4
 * How to Start: To test code use PetRunner */
 
public class Cat extends Pet
{
    private String breed;
    
    public Cat(String nm, String brd)
    {
        super(nm);
        breed = brd;
    }
    
    public String speak()
    {
        return "Meow";
    }
    
    
}