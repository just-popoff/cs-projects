/**
 * Filter that flips the image horizontally.
 */
public class IntensifyFilter implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int blue;
        int red;
        int green;
        
        for (int row = 0; row < data.length / 2; row++) {
            for (int col = 0; col < data[row].length; col++) {
                Pixel temp = data[row][col];
                data[row][col] = data[data.length - row - 1][col];
                data[data.length - row - 1][col] = temp;
            }
        }
        pi.setData(data);
    }
}