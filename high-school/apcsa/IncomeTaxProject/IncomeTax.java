/**
 * Write a description of class IncomeTaxStudent here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
/**
 * Income Tax shows how the progressive tax is calculated for an single individual ( from   http://www.moneychimp.com/features/tax_BRACKETs.htm   ) 
 * Using the constants below, create a program that calculates the tax for a Single taxpayer. The government periodically makes changes to values defined
 * by the constants, so be sure to use the constants in such a way, that if they are changed, the program will calculate the tax correctly.
*/
public class IncomeTax
{
   private static final int BRACKET1LOW = 0;
   private static final int BRACKET1 = 9275;
   private static final int BRACKET2 = 37650;
   private static final int BRACKET3 = 91150;
   private static final int BRACKET4 = 190150;
   private static final int BRACKET5 = 413350;
   private static final int BRACKET6 = 415050;
   
   private static final double TAX_RATE1 = 0.10;
   private static final double TAX_RATE2 = 0.15;
   private static final double TAX_RATE3 = 0.25;
   private static final double TAX_RATE4 = 0.28;
   private static final double TAX_RATE5 = 0.33;
   private static final double TAX_RATE6 = 0.35;
   private static final double TAX_RATE7 = 0.396;
   
   /** precondition: taxableIncome >= 0
    * @return the percentage of the top tax bracket for which taxableIncome qualifies.
    */
   public double taxBracket( double taxableIncome )
   {
      return 0.0;
   }
   
   /** precondition: taxableIncome >= 0
    * @return the amount of tax that taxableIncome indicates.
    */
   public double taxOwed( double taxableIncome )
   {
       return 0.0;
    }
   /** precondition: taxableIncome >= 0
    * @return the percentage your taxableIncome you pay in tax.
    */   
   public double percentageOfIncome( double taxableIncome )
   {
      return 0.0;
   }
} 