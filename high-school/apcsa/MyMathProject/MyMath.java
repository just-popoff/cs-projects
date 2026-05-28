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
         System.out.println("Expected: , Actual: " + facOut);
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
         
         /*
         first100Prime();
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
        int i = 0;
        for(int k = 1; k < 100; k++)
        {
                if (isPrime(k))
                {
                    i++;
                    System.out.println( "" + k + " is a prime number");
                }
        }
        return;
    }   
    public static boolean isPrime(int k)
    {
        long m = (long)Math.sqrt(k);
        for (long i = 1; i <= m; i++)
        {
            if(k % (i + 1) == 0)
            {
                return false;
            }
        }
        return true;
    }
    public static long bigPrime(int k)
    {
        while(true)
        {
            k++;
            if(isPrime(k))
            {
                return k;
            }
        }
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
        int j = k * 2 - 1;
        String row = "";
        String spaces = "";
        int n;
        for (int i = (k + 1); i > 1; i--)
        {
            row = "";
            for (n = j - 1; j >= 1; j--)
            {
                row += "*";
            }
            row = spaces + row;
            System.out.println(row);
            j = j - 2;
            spaces = spaces + " ";
            j =  (i - 2) * 2 - 1;
            n = j;
        }
    }
    public static void reverseRowOfStars(int k)
    {
        int j = k * 2 - 1;
        int z = 1;
        String row  = "";
        String spaces = "";
        int n;
        for (int i = (k + 1); i > 1; i--)
        {
            spaces = "";
            for(int b = (j / 2); b>= 1; b--)
            {
                spaces = spaces + " ";
                row = "";
            }
            for (n = 1; n <= z; n++)
            {
                row += "*";
            }
            row = spaces + row;
            System.out.println(row);
            j -= 2;
            spaces = spaces + " ";
            j = (i - 2) * 2 - 1;
            z += 2;
        }
    }
    public static void timesTables(int k)
    {
        for (int j = 1; j <= k; j++)
        {
            for (int i = 1; i <= k; i++)
            {    
                if((i * j) < 10)
                {
                    System.out.print("     " + (i * j));
                }
                else if((i * j) < 100)
                {
                    System.out.print("    " + (i * j));
                }
                else
                {
                    System.out.print("   " + (i * j));
                }
            }
            System.out.println();
        }
        for(int i = 1; i <= k; i++)
            System.out.print("------");
    }
    public static boolean isPerfect(int k)
    {
        int total = 0;
        for(int i = 1; i <= k / 2; i++)
        {
            if (k % i == 0)
            {
                if (i != k)
                {
                    total = total + i;
                }
            }
        }
        if (total == k)
        {
            return true;
        }
        return false;
    }
    public static long myMersenne(int k)
    {
        if (isPrime(k * k - 1))
        {
            return 1;
        }
        else
        {
            return 0;
        } 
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