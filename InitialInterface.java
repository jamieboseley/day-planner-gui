import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;
import javax.swing.border.Border;

public class InitialInterface extends JFrame
{
    // Dimensions in pixels
    public static final int WIDTH = 600; // TODO: Change dimensions?
    public static final int HEIGHT = 400;
    
    // TODO: For testing!!!
    public static void main(String[] args)
    {
        InitialInterface test = new InitialInterface();
    }

    public InitialInterface()
    {
        // Create JFrame with title
        super("DayPlanner");
        setSize(new Dimension(WIDTH, HEIGHT));

        // Set close option
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);

        // Create menu & menu items
        JMenuBar topMenuBar = new JMenuBar();
        JMenu topMenu = new JMenu("Commands");
        JMenuItem addChoice = new JMenuItem("Add");
        JMenuItem searchChoice = new JMenuItem("Search");
        JMenuItem quitChoice = new JMenuItem("Quit");

        // Create action listeners
        addChoice.addActionListener(new AddListener());
        searchChoice.addActionListener(new SearchListener());
        quitChoice.addActionListener(new QuitListener());

        // Add to menu and add to menubar
        topMenu.add(addChoice);
        topMenu.add(searchChoice);
        topMenu.add(quitChoice);
        topMenuBar.add(topMenu);

        // Set menu to top bar
        setJMenuBar(topMenuBar);

        // Create welcome and instruction labels
        JLabel welcomeMessage = new JLabel("Welcome to DayPlanner.");
        JLabel instructionMessage = new JLabel("Choose a command from the \"Commands\" menu above for adding an \nactivity, searching activities, or quitting the program.");
        
        // Create container
        Container landingMessage = new Container();
        landingMessage.setLayout(new GridLayout(2, 1));
        landingMessage.add(welcomeMessage);
        landingMessage.add(instructionMessage);

        // Add container to frame
        add(landingMessage, BorderLayout.CENTER);
    }

    private class AddListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            new AddActivityInterface();
            dispose();
        }
    }

    private class SearchListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            new SearchActivityInterface();
            dispose();
        }
    }

    private class QuitListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            System.exit(1);
        }
    }
}