public class Binary implements Bin
{
    private int[] bit;
    private final static int REGISTER_SIZE = 8;
    
    public Binary() 
    {
        bit = new int[REGISTER_SIZE];
    } 
   
    public Binary (String bitString)
    {
        this();
        for (int i = 0; i < bitString.length(); i++)
        {
            if (bitString.substring(i, i+1).equals("1"))
                this.bit[i] = 1;
            else 
                this.bit[i] = 0;
        }
        //student to write code that places each "1" and "0" into a
        //seperate space in the array from left to right
    }
    
    public Binary (int[] digits)
    {
        this();
        
        //student needs to write code that copes the 1s and 0s from ditits
        //to the bit array
    }
    
    public Binary(int num)
    {
        this();
        //this will call the int2bin method once it is written
        //then it will load that binary array into bit 
    }
    
    public String toString()
    {
        String answer = "";
        for(int i = 0; i < bit.length; i++)
        {
            if(bit[i] == 1)
                answer += "1";
            else
                answer += "0";
        }
        return answer; //has to convert the bit array to a readable string
    }
    
    public Binary not()
    {
        int[] answer = new int[REGISTER_SIZE];
        for(int i = 0; i < bit.length; i++)
        {
            if(bit[i] == 0)
                bit[i] = 1;
            else 
                bit[i] = 0;
        }
        return new Binary(answer);
    }
    
    public Binary or(Binary rhs)
    {
        int[] answer = new int[REGISTER_SIZE];
        //this will compare bit with rhs and place a 1 in each array element
        //if either ths or bit has a 1
        return new Binary(answer);
    }
    
    public Binary and(Binary rhs)
    {
        int[] answer = new int[REGISTER_SIZE];
        for(int i = 0; i < bit.length; i++)
        {
            
        }
        //this will compare bit with rhs and place a 1 in each array element in answer
        //only if both arry elements in bit and rhs are 1
        return new Binary(answer);
    }
    
    public Binary add(Binary rhs)
    {
        int[] answer = new int[REGISTER_SIZE];
        int carry = 0;
        //this method will add two binary numbers, bit and rhs and return the 
        return new Binary(answer);
    }
    
    public Binary twosComplement()
    {
        int[] answer = new int [REGISTER_SIZE];
        //find the negative representation of a number
        return new Binary(answer);
    }
    
    public Binary int2bin(int number)
    {
        int[] answer = new int[REGISTER_SIZE];
        //converts an integer to a binary number
        return new Binary(answer);
    }
    
    public Binary rotateRight()
    {
        int[] answer = new int[REGISTER_SIZE];
        //rotates the bits in a binary number one position to the right
        //divide by 2
        return new Binary(answer);
    }
    
    public Binary rotateLeft()
    {
        int[] answer = new int [REGISTER_SIZE];
        //rotates the bits in a binary number one position to the right
        //multiply by 2
        return new Binary(answer);
    }
    
    public int bin2int()
    {
        return 999999;
    }
    
    public static void main(String[] args)
    {
        Binary first = new Binary("00000101"); //5
        Binary second = new Binary("00000110"); //6
        System.out.println(first + " = 00000101");
        System.out.println(second + " = 00000110");
        Binary third = new Binary("00101111");
        third.not();
        System.out.println(third + " = 11010000");
                       Binary fourth = new Binary("10101101");
                       Binary fifth = new Binary ("11001011");
        System.out.println(fourth.and(fifth) + " = 10001001");
    }
}