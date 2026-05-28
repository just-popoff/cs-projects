/* Project: Learning Inheritence 
 * Author: Justin Popoff
 * Date: 9/3/19
 * Period: 4
 * How to Start: To test code use PetRunner */
 
public class Pet
{
    private int licenseID;
    private String name;
    
    //constructor
    public Pet(String nm)
    {
        licenseID = findNextID();
        name = nm;
    }
    
    public String speak()
    {
        return "animal noise";
    }
    
    public int getLicenseID()
    {
        return licenseID;
    }
    
    public int findNextID()
    {
        return (int) (1000 * Math.random());
    }
}
 