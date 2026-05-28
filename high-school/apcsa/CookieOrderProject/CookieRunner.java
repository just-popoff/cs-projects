public class CookieRunner
{
    public static void main (String[] args)
    {
        MasterOrder goodies = new MasterOrder();
        goodies.addOrder(new CookieOrder("Chocolate chip", 1));
        goodies.addOrder(new CookieOrder("Shortbread", 5));
        goodies.addOrder(new CookieOrder("Macaroon", 2));
        goodies.addOrder(new CookieOrder("Chocolate chip", 3));
        
        System.out.println(goodies);
        System.out.println(goodies.getTotalBoxes());
        
        int numRemoved = goodies.removeVariety("Chocolate chip");
        System.out.println(goodies);
        System.out.println(numRemoved);
        
        numRemoved = goodies.removeVariety("Brownie");
        System.out.println(goodies);
        System.out.println(numRemoved);
        
    }
}