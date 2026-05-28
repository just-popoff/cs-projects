/* Project: Fractionator 
 * Author: Justin Popoff
 * Date: 
 * Period: 4
 * How to Start: Run FractionRunner */
 
 public class Fraction
{
    
    //fields
    private int numerator;
    private int denominator;
    
    //constructors 
    public Fraction(int numer, int denom)
    {
        numerator = numer;
        denominator = denom;
    }
    
    public Fraction(int numer)
    {
        numerator = numer;
        denominator = 1;
    }
    
    public Fraction(int whole, int numer, int denom)
    {
        numerator = (whole *  denom) + numer;
        denominator = denom;
    }
    
    //methods
    public int getNumerator()
    {
        return numerator;
    }
    
    public int getDenominator()
    {
        return denominator;
    }
    
    public String toString()
    {
        if(denominator < 0)
        {
            return "-" + numerator + "/" + (denominator * -1);  
        } else 
        {
            return numerator + "/" + denominator;
        }
    }
    
    public double toDecimal()
    {
        return ((double) numerator)/denominator;
    }
    
    public Fraction reciprocal()
    {
        return new Fraction(denominator, numerator);
    }
    
    public Fraction multiply(Fraction rhs)
    {
        return new Fraction(numerator * rhs.getNumerator(), denominator * rhs.getDenominator());
    }
    
    public Fraction multiply(int whole)
    {
        return new Fraction(numerator * whole, denominator);
    }
    
    public Fraction divide(Fraction rhs)
    {
        return new Fraction(numerator * rhs.getDenominator(), denominator * rhs.getNumerator());
    }
    
    public Fraction divide(int whole)
    {
        return new Fraction(numerator / whole, denominator);
    }
    
    public Fraction add(Fraction rhs)
    {
        int newNumer = (numerator * rhs.getDenominator());
        int newRhsNumer = (denominator * rhs.getNumerator());
        return new Fraction((newNumer + newRhsNumer), (denominator * rhs.getDenominator()));
    }
    
    public Fraction subtract(Fraction rhs)
    {
        int newNumer = (numerator * rhs.getDenominator());
        int newRhsNumer = (denominator * rhs.getNumerator());
        return new Fraction((newNumer - newRhsNumer), (denominator * rhs.getDenominator()));
    }
}