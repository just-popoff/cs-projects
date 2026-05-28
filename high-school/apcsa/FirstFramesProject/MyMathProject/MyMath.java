public class MyMath
{
    public static void main(String[] args)
    {
        int sosOut = 0;
        sosOut = sumOfSquares(100);
        System.out.println("Testing Sum of Squares");
        System.out.println("-----------------------------------------------");
        System.out.println("Expected: 338,350  Actual: "+ sosOut);
     
        System.out.println("Testing Divide by 2");
        System.out.println("-----------------------------------------------");
        int divOut = 0;
        divOut = divideBy2(6);
        System.out.println("Expected: 2, Actual: " + divOut);
        divOut = divideBy2(23);
        System.out.println("Expected: 4, Actual: " + divOut);
        divOut = divideBy2(1024);
        System.out.println("Expected: 10, Actual: " + divOut);
        System.out.println();
        long facOut = 0;
        System.out.println("Testing Factorial");
        System.out.println("-----------------------------------------------");
        facOut = myFactorial(3);
        System.out.println("Expected: 6, Actual: " + facOut);
        facOut = myFactorial(10);
        System.out.println("Expected: 3,628,800, Actual: " + facOut);
        facOut = myFactorial(20);
        System.out.println("Expected: 2,432,902,008,176,640,000, Actual: " + facOut);
    
        System.out.println();
        System.out.println("Testing sum of reciprocals");
        System.out.println("-----------------------------------------------");
        double recipOut = 0.0;
        double answerOut = (Math.PI * Math.PI)/6.0;
        recipOut = sumOfRecip(2);
        System.out.println("Expected close to: " + answerOut + " Actual: "+recipOut);
        recipOut = sumOfRecip(10);
        System.out.println("Expected closer to: " + answerOut + " Actual: " + recipOut);
        recipOut = sumOfRecip(1000);
        System.out.println("Expected very close to: " + answerOut + " Actual: " + recipOut);
      
        first100Prime();
        /*
        first4Perfect();
        first6Mersenne();
        */
    }
    public static int sumOfSquares(int k)
    {
        int sum = 0;
        for(int i = 0;i <= k; i++)
        {
            sum += (i * i);
        }
        return sum;
    }
    public static long myFactorial(int k)
    {
        long sum = k;
        while(k > 1)
        {
            k--;
            sum *= k;
        }
        return sum;
    }
    public static double sumOfRecip(int k)
    {
        double sum = 1.0;
        while(k > 1)
        {
            sum += 1.0/(k * k);
            k--;
        }
        return sum;  
    }
    public static int divideBy2(int k)
    {
        int divis = 0;
        while(k > 1)
        {
            k /= 2;
            divis++;
        }
        return divis;
    }
    public static void first100Prime()
    {
        for(int k = 1; k < 100; k++)
                if (isPrime(k))
                    System.out.println( "" + k + " is a prime number");
        return;
    }
    public static boolean isPrime(int k)
    {
        for(int i = 0; i < Math.sqrt(k); i++)
        {
            if(Math.sqrt(k)%i == 0)
            {
                return true;
            }
            else 
            {
                return false;
            }
        }
        return true;
    }
    public static void first4Perfect()
    {
        int count = 0;
        int checkNum = 0;
        while (count <= 4)
        {
            if (isPerfect(checkNum))
            {
                System.out.println("" + checkNum + " is a perfect number");
                count++;
            }
            checkNum++;
        }
        return;
    }
    public static void rowOfStars(int k)
    {
        
    }
    public static void timesTables(int k)
    {
        
    }
    public static boolean isPerfect(int k)
    {
        int sum = 0;
        int i = 0;
        while(sum < k)
        {
            if(k%sum == 0)
            {
                sum += i;
                i++;
            }
        }
        return true; 
    }
    public static long myMersenne(int k)
    {
        return 0;         // replace with correct code
    }
    public static void first6Mersenne()
    {
            int countPerfect = 0;
            int checkNum = 1;
            long mersenneResult = 0;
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
        
    }
    public static long myMersennePerfect(long merseene, int n)
    {
        return (long) 0;   // your code here.  Finds the perfect number associated with each Mersenne Prime
    }
}