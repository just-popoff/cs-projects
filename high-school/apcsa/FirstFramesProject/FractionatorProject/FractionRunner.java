/* Project: Fractionator 
 * Author: Justin Popoff
 * Date: 
 * Period: 4
 * How to Start: Run FractionRunner */
 
public class FractionRunner
{
    public static void main(String[] args)
    {
        Fraction oneFifth = new Fraction(1,5);
        Fraction sixSevenths = new Fraction(6,7);
        Fraction oneThreeFourths = new Fraction(1,3,4);
        Fraction wholeFifteen = new Fraction(15);
        Fraction negFrac = new Fraction(4, -5);
        Fraction reciprocalTest;
        Fraction divideTest;
        Fraction multiplyTest;
        Fraction addTest;
        Fraction subtractTest;
        
        Fraction bonusNegFirst;
        Fraction bonusNegSecond;
        
        //Test multiply and Divide
        
        System.out.println("             Expected         Actual");
        System.out.println(" ");
        System.out.print("Original       1/5            ");
        System.out.println(oneFifth);
        System.out.print("Original       6/7            ");
        System.out.println(sixSevenths);
        System.out.print("Original       7/4            ");
        System.out.println(oneThreeFourths);
        System.out.print("Original      15/1             ");
        System.out.println(wholeFifteen);
        System.out.println(" ");
        System.out.print("Reciprocal     4/7           ");
        reciprocalTest = oneThreeFourths.reciprocal();
        System.out.println(reciprocalTest);
        System.out.print("Multiply      6/35          ");
        multiplyTest = oneFifth.multiply(sixSevenths);
        System.out.println(multiplyTest);
        divideTest = wholeFifteen.divide(oneFifth);
        System.out.print("Divide        75/1           ");
        addTest = oneFifth.add(oneThreeFourths);
        System.out.println(divideTest);
        System.out.print("Add           39/20          ");
        System.out.println(addTest);
        System.out.print("Subtract      31/20          ");
        subtractTest = oneThreeFourths.subtract(oneFifth);
        System.out.println(subtractTest);   
        
        //Bonus Challenge - Negative Fractions
        
        System.out.print("Neg Numer    -23/35           ");
        bonusNegFirst = oneFifth.subtract(sixSevenths);
        System.out.println(bonusNegFirst);
        System.out.print("Neg Denom     -4/25           ");
        bonusNegSecond = oneFifth.multiply(negFrac);
        System.out.println(bonusNegSecond);
               
    }
}