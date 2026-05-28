public class IncomeTaxRunner
{
    public static void main(String[] args)
    {
        IncomeTaxStudent testIt = new IncomeTaxStudent();
        System.out.println("Checking taxBracket code");
        System.out.println("----------------------------------------------");
        System.out.println("Expected                Actual");
        System.out.println("--------                ------");
        System.out.println("0.1 \t\t\t" + testIt.taxBracket(100.00));
        System.out.println("0.1 \t\t\t" + testIt.taxBracket(1000.00));
        System.out.println("0.15 \t\t\t" + testIt.taxBracket(10000.00));
        System.out.println("0.25 \t\t\t" + testIt.taxBracket(40000.00));
        System.out.println("0.28 \t\t\t" + testIt.taxBracket(100000.00));
        System.out.println("0.33 \t\t\t" + testIt.taxBracket(200000.00));
        System.out.println("0.35 \t\t\t" + testIt.taxBracket(414000.00));
        System.out.println("0.396 \t\t\t" + testIt.taxBracket(600000.00));
        System.out.println();
        System.out.println("Checking taxOwed code");
        System.out.println("---------------------------------------------");
        System.out.println("Expected                Actual");
        System.out.println("--------                ------");
        System.out.println("10.0 \t\t\t" + testIt.taxOwed(100.00));
        System.out.println("100.0 \t\t\t" + testIt.taxOwed(1000.00));
        System.out.println("1036.25 \t\t" + testIt.taxOwed(10000.00));
        System.out.println("5,771.25 \t\t" + testIt.taxOwed(40000.00));
        System.out.println("21,036.75 \t\t" + testIt.taxOwed(100000.00));
        System.out.println("49,529.25 \t\t" + testIt.taxOwed(200000.00));
        System.out.println("120,162.25 \t\t" + testIt.taxOwed(414000.00));
        System.out.println("193,769.95 \t\t" + testIt.taxOwed(600000.00));
        System.out.println();
        System.out.println("Checking percentageOfIncome code");
        System.out.println("---------------------------------------------");
        System.out.println("Expected                Actual");
        System.out.println("--------                ------");
        System.out.println("0.1 \t\t\t" + testIt.percentageOfIncome(100.00));
        System.out.println("0.1 \t\t\t" + testIt.percentageOfIncome(1000.00));
        System.out.println("0.1036 \t\t\t" + testIt.percentageOfIncome(10000.00));
        System.out.println("0.1443 \t\t\t" + testIt.percentageOfIncome(40000.00));
        System.out.println("0.2104 \t\t\t" + testIt.percentageOfIncome(100000.00));
        System.out.println("0.2476 \t\t\t" + testIt.percentageOfIncome(200000.00));
        System.out.println("0.2902 \t\t\t" + testIt.percentageOfIncome(414000.00));
        System.out.println("0.3229 \t\t\t" + testIt.percentageOfIncome(600000.00));
        
    }
}