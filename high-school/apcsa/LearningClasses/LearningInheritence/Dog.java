package LearningInheritence;

/* Project: Learning Inheritence 
 * Author: Justin Popoff
 * Date: 9/3/19
 * Period: 4
 * How to Start: To test code use PetRunner */
 
public class Dog extends Pet
{
    private String breed;
    private int akcNum;
    
    public Dog(String nm, String brd)
    {
        super(nm);
        breed = brd;
        akcNum = getNewAkcNum();
    }
    
    public String speak()
    {
        return "Bork";
    }
    
    public int getNewAkcNum()
    {
        return (int) (10000 * Math.random()); 
    }
}
