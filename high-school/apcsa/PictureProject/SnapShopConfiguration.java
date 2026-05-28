/**
 * A class to configure the SnapShop application
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SnapShopConfiguration
{
    /**
     * Method to configure the SnapShop.  Call methods like addFilter
     * and setDefaultFilename here.
     * @param theShop A pointer to the application
     */
    public static void configure(SnapShop theShop)
    {   theShop.setDefaultFilename("monet.jpg");
        theShop.addFilter(new FlipHorizontalFilter(), "Flip Horizontal");
        theShop.addFilter(new FlipVerticalFilter(), "Flip Vertical");
        theShop.addFilter(new NegativeImageFilter(), "Reverse Image");  
        theShop.addFilter(new greyScale(), "Gray Scale Image" );
        theShop.addFilter(new darkenBy10(), "Darken Image By 10");
        theShop.addFilter(new lightenBy10(), "Lighten Image by 10" );
        theShop.addFilter(new GuassianBlurFilter(), "Gaussian Blur Image"); 
        theShop.addFilter(new LaplacianFilter(), "Laplacian Image");  
        theShop.addFilter(new UnsharpMaskingFilter(), "Unsharp Masking Image");
        theShop.addFilter(new EdgyFilter(), "Edgy Image");
        theShop.addFilter(new IntensifyFilter(), "Intensify Image" );
        theShop.addFilter(new EmbossFilter(), "Emboss Filter" );
        theShop.addFilter(new SomethingCool(), "Something Cool");
        theShop.addFilter(new greenByGreen(), "Image g r e e n");
        theShop.addFilter(new redByRed(), "image r e d");
        theShop.addFilter(new blueByBlue(), "image b l u e");
        theShop.addFilter(new purpleByPurple(), "image p u r p l e");
        theShop.addFilter(new turqosiseByTurqosise(), "image t u r q u i s e");
        theShop.addFilter(new yellowByYellow(), "image y e l l o w");
    }
}