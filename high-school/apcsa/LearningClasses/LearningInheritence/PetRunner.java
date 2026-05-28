/* Project: Learning Inheritence 
 * Author: Justin Popoff
 * Date: 9/3/19
 * Period: 4
 * How to Start: To test code use PetRunner */
 
public class PetRunner
{
    public static void main(String[] args)
    {
        Pet llama = new Pet("James");
        Cat mrWithers = new Cat("Mr. Withers", "Siamese");
        Dog duke = new Dog("Duke", "Beagle");
        
        System.out.println(llama.speak());
        System.out.println(mrWithers.speak());
        System.out.println(duke.speak());
        
        Pet finn = new Cat("Finn", "Tabby");
        Pet beau = new Cat("Beau", "Poodle");
        
        System.out.println(finn.speak());
        System.out.println(beau.speak());
    }
}