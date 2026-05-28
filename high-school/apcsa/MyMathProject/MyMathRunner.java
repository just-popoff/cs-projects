public class MyMathRunner extends MyMath
{
    public static void main(String[] args)
    {
        testSumOfSquares();
        testMyFactorial();
        testSumOfRecip();
        first100Prime();
        //testBigPrime();
        testTimesTables();
        testRowOfStars();
        first4Perfect();
        first6Mersenne();       
    }
    public static void testSumOfSquares()
    {
        int sumResult = 0;
        System.out.println("Results from Sum of Squares");
        System.out.println("------------------------------");
        sumResult = sumOfSquares(100);
        System.out.println("Expected: 338,350 Actual: " + sumResult);
        System.out.println(" ");
          
    }
    public static void testMyFactorial()
    {
        System.out.println("Results from myFactorial");
        System.out.println("------------------------------");
        long factorialOutput = myFactorial(3);
        System.out.println("Expected: 6. Actual: " + factorialOutput);
        factorialOutput = myFactorial(10);
        System.out.println("Expected: 3,628,800, Actual: " + factorialOutput);
        factorialOutput = myFactorial(20);
        System.out.println("Expected: 2,432,902,008,176,640,000, Actual: " + factorialOutput);
        System.out.println(" ");   
    }
    public static void testSumOfRecip()
    {
        System.out.println("Results from Extra Credit sumofRecip()");
        System.out.println("------------------------------");
        double expectedOutput = Math.PI*Math.PI / 6.0;
        double recipOutput = 0.0;
        recipOutput = sumOfRecip(10);       
        System.out.println("Expected to be close to: " + expectedOutput + " Actual: " + recipOutput);           
        recipOutput = sumOfRecip(10000);
        System.out.println("Expected to be close to: " + expectedOutput + " Actual: " + recipOutput);
        System.out.println();
    }
    public static void first100Prime() // put a call to this method in main
    {
        System.out.println("Results from isPrime()");
        System.out.println("------------------------------");
        for (int k = 4; k < 20; k++)
            if (isPrime(k))
                System.out.println( "" + k + " is a prime number");
        System.out.println();
        return;
    }
    /*public static void testBigPrime()
    {
        int bigPrimeOut = bigPrime(10000);
        System.out.println("Results from bigPrime()");
        System.out.println("------------------------------");
        System.out.println("Expected: 10007 Actual: " + bigPrimeOut);
        System.out.println();
    }*/
    public static void testRowOfStars()
    {
        System.out.println("Results from rowOfStars()");
        System.out.println("------------------------------");
        rowOfStars(1);
        System.out.println("---------------Again----------");
        rowOfStars(5);
        System.out.println("---------------Again----------");
        rowOfStars(17);
        System.out.println();
    }
    public static void testTimesTables()
    {
        System.out.println("Results from timesTables()");
        System.out.println("------------------------------");
        timesTables(12);
        System.out.println("---------------Again----------");
        timesTables(10);
        System.out.println("---------------Again----------");
        timesTables(20);
        System.out.println();
    }
    public static void first4Perfect()
    {
        int count = 0;
        int k = 2;
        System.out.println("Finding the first 4 perfect numbers");
        System.out.println("-----------------------------------");
        while (count < 4)
        {
            if (isPerfect(k))
            {
                System.out.println("" + k + " is a perfect number");
                count++;
            }
            k++;
        }
        System.out.println();
    }
    /*public static void first6Mersenne()
    {
        int countPerfect = 0;
        int checkNum = 1;
        int mersenneResult = 0;
        System.out.println("Finding the first 6 Mersenne Primes and their perfect numbers");
        System.out.println("-------------------------------------------------------------");        
        while (countPerfect <= 6)
        {
            mersenneResult = myMersenne(checkNum);
            if (mersenneResult != 0)
            {
                System.out.println("Mersenne Prime: " + checkNum + " Perfect Number: " + myMersennePerfect(mersenneResult,checkNum));
                countPerfect++;
            }
            checkNum++;
        }
        System.out.println();
    }*/
}