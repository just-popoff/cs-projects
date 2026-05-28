public class SomethingCool implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int blue;
        int red;
        int green;
        
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++){
                 blue = data[row][col].getBlue();
                 red = data[row][col].getRed();
                 green = data[row][col].getGreen();
                 
                 blue = Math.abs(255 - green);
                 data[row][col].setBlue(blue);
                 
                 red = Math.abs(255 - blue);
                 data[row][col].setRed(red);
                 
                 green = Math.abs(255 - green);
                 data[row][col].setGreen(green);
                 
            }
        }

        pi.setData(data);
    }
}