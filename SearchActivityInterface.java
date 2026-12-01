import javax.swing.JFrame;
import java.awt.Dimension;

public class SearchActivityInterface extends JFrame
{
    // Dimensions in pixels
    public static final int WIDTH = 600; // TODO: Change dimensions?
    public static final int HEIGHT = 400;

    public SearchActivityInterface()
    {
        // Initial frame setup
        super("DayPlanner");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(new Dimension(WIDTH, HEIGHT));
        setVisible(true);
    }
}
