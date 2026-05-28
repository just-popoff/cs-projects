public interface Bin
{
    public String toString();
    
    public Binary not();
    
    public Binary or(Binary rhs);
    
    public Binary and(Binary rhs);
    
    public Binary add(Binary rhs);
    
    public Binary rotateLeft();
    
    public Binary rotateRight();
    
    public Binary twosComplement();
    
    public Binary int2bin(int num);
    
    public int bin2int();
}