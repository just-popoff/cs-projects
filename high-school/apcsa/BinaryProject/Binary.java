public class Binary implements Bin
{
    private int[] bit;
    private final static int REGISTER_SIZE = 8;
    
    
    public Binary()
    {
        bit = new int[REGISTER_SIZE];
    }
    
     public Binary(String bitString)
    {
       this();
       for (int i = 0; i <= bitString.length() - 1; i++)
       {
         if(bitString.substring(i, i+1).equals("1"))
            bit[i] = 1;
            
         else
            bit[i] = 0;
       }
    }  
    public Binary (int[] digits)
    {
        this();
        bit = digits; 
    }   
    public Binary (int num)
    {
        this();
    }
          public  String toString()
    { 
       String answer = "";
       for (int i = 0; i < bit.length ; i++)
     {
         if(bit[i] == 1)
            answer += "1";
         else
           answer += "0";
      }
       return answer;
    }

     public Binary not()
    {
        int[] answer = new int[REGISTER_SIZE];
        
        for(int i = 0; i < bit.length; i++)
        {
            if(bit[i] == 0)
           {
            answer[i] = 1;   
           }
           else
           {
            answer[i] = 0;
           }
        }
        return new Binary(answer);
      }
    
    public Binary or(Binary rhs)
     {
        int[] answer = new int[REGISTER_SIZE];
        
        for(int i = 0; i < bit.length; i++)
        {
           if(bit[i] == 1 || rhs.bit[i] == 1)
           {
            answer[i] = 1;   
           }
           else
           {
            answer[i] = 0;
           }
        }
        
        return new Binary(answer);
    }
    
    public Binary and(Binary rhs)
    {
        int[] answer = new int[REGISTER_SIZE];
                for(int i = 0; i < bit.length; i++)
        {
           if(bit[i] == 1 && rhs.bit[i] == 1)
           {
            answer[i] = 1;   
           }
           else
           {
            answer[i] = 0;
           }
        }
        return new Binary(answer);
    }
    
    public Binary add(Binary rhs)
    {
        int[] answer = new int[REGISTER_SIZE];
        int carry = 0;
        for(int i = bit.length - 1; i >= 0; i--)
        {
           if(bit[i] + rhs.bit[i] + carry == 2)
           {
              carry = 1;  
              answer[i] = 0;
            }
           else if(bit[i] + rhs.bit[i] + carry == 3)
           {
              carry = 1;
              answer[i] = 1;
            }
            else if(bit[i] + rhs.bit[i] + carry == 1)
            {
             carry = 0;
             answer[i] = 1;
            }
            else
            {
            carry = 0;
            answer[i] = 0;
        
           }
        }
        return new Binary(answer);
    }
     
     public Binary twosComplement()
    {
        int[] answer = new int[REGISTER_SIZE];
        int carry = 0;
                for(int i = 0; i < bit.length; i++)
        {
            if(bit[i] == 0)
           {
            answer[i] = 1;   
           }
           else
           {
            answer[i] = 0;
           }
        }
            answer[answer.length - 1] += 1;
                    for(int i = answer.length - 1; i >= 0; i--)
          {  
          if(answer[i] + carry == 2)
           {
              carry = 1;  
              answer[i] = 0;
            }
            else if(answer[i] + carry == 1)
            {
             carry = 0;
             answer[i] = 1;
            }
            else
            {
             carry = 0;
            answer[i] = 0;
            } 
        }
     
        return new Binary(answer);
        
    }
    
      public Binary int2bin(int number)
    {
       int[] answer = new int [REGISTER_SIZE];
       int x = number;
       for(int i = 0; i <= bit.length - 1; i++)
        {
           if(number >= 128 && i == 0)
           {
            number -= 128;
            answer[i] = 1;
           }
           else if(number >= 64 && i == 1)
           {
           number -= 64; 
           answer[i] = 1;
           }
           else if (number >= 32 && i == 2)
           {
             number -= 32;  
             answer[i] = 1;
           }
           else if(number >= 16 && i == 3)
           {
            number -= 16;  
            answer[i] = 1;
           }
           else if(number >= 8 && i == 4)
           {
            number -= 8;  
            answer[i] = 1;
           }
           else if (number >= 4 && i == 5)
           {
            number -= 4;   
            answer[i] = 1;
           }
           else if(number >= 2 && i == 6)
           {
            number -= 2; 
            answer[i] = 1;
           }
           else if(number == 1)
           {
            number -= 1;
            answer[i] = 1;
           }
           else
           {
           answer[i] = 0; 
           }
        }
         answer[0] = bit[7];
       return new Binary(answer);
     }
    
     public Binary rotateLeft()
    {
      int[] answer = new int [REGISTER_SIZE];
      
      for(int i = 0; i <= bit.length - 2; i++)
        {
            answer[i] = bit[i + 1];
        }
         answer[0] = bit[7];
       return new Binary(answer);
    }
    
      public Binary rotateRight()
    {
      int[] answer = new int [REGISTER_SIZE];
      
      for(int i = bit.length - 1; i >= 1; i--)
        {
            answer[i] = bit[i - 1];
        }
         answer[7] = bit[0];
       return new Binary(answer);
    }
   
    public int bin2int()
    {
      int number = 0;
      for(int i = 0; i <= bit.length - 1; i++)
        {
         if(bit[i] == 1&& i == 0)
           {
            number += 128;
           }
           else if(bit[i] == 1 && i == 1)
           {
           number += 64; 
           }
           else if (bit[i] == 1 && i == 2)
           {
             number += 32;  
           }
           else if(bit[i] == 1 && i == 3)
           {
            number += 16;  
           }
           else if(bit[i] == 1 && i == 4)
           {
            number += 8;  
           }
           else if (bit[i] == 1 && i == 5)
           {
            number += 4;   
           }
           else if(bit[i] == 1 && i == 6)
           {
            number += 2; 
           }
           else if(bit[i] == 1)
           {
            number += 1;
           }
           else
           {
           number += 0; 
           }
           
         
        }
      return number;
    }
    
   
     public static void main(String[] args)
    {  
        System.out.println("Actual    Expected");
        System.out.println("--------------------");
        Binary five = new Binary("00000101");  // 5
        Binary six = new Binary("00000110"); // 6
        System.out.println(five + " = 00000101     Checking toString()");
        System.out.println(six + " = 00000110");
        Binary fortySeven = new Binary("00101111");  // 47
        Binary negFortySeven = fortySeven.not();
        System.out.println(negFortySeven + " = 11010000     Checking not()");
        System.out.println(negFortySeven.or(six) + " = 11010110     Checking or()");
        System.out.println(five.and(six) + " = 00000100     Checking and()");
        Binary seven = new Binary("00000111"); // 7
        System.out.println(seven.twosComplement() + " = 11111001     Checking twosComplement()");  // -7
        Binary ten = new Binary("00001010"); // 10
        System.out.println(ten + " = 00001010     Checking 10");
        Binary negTen = ten.twosComplement(); // -10
        System.out.println(negTen + " = 11110110     Checking -10");
        System.out.println(five.add(six) + " = 00001011     Checking 5 + 6 = 11");// 5 + 6 = 11
        System.out.println(five.add(negTen) + " = 11111011     Checking 5 - 10 = -5");  // 5 -10 = -5
           
        Binary intester = new Binary("00000000");       
        System.out.println(intester.int2bin(8) + " = 00001000     Checking int2bin()");
        System.out.println(intester.int2bin(7) + " = 00000111     Checking int2bin()");
        
        Binary rotatel = new Binary ("00001100");
        Binary rotater = new Binary ("01000101"); 
        System.out.println(rotater.rotateLeft() + " = 10001010     Checking 69 to 138");
        System.out.println(rotatel.rotateRight() + " = 00000110     Checking 12 to 6");
        
        Binary bintester = new Binary("00011101");
        System.out.println(bintester.bin2int() + " = 29                 Checking bin2int()");
   }

}