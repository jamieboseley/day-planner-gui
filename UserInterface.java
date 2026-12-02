import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.CardLayout;

public class UserInterface extends JFrame
{
    // Dimensions in pixels
    public static final int WIDTH = 600; // TODO: Change dimensions?
    public static final int HEIGHT = 400;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel initialInterface;
    private JPanel addActivityInterface;
    private JPanel searchActivityInterface;
    
    // TODO: For testing!!!
    public static void main(String[] args)
    {
        UserInterface test = new UserInterface();
    }

    public UserInterface()
    {
        // Create JFrame with title
        super("DayPlanner");
        setSize(new Dimension(WIDTH, HEIGHT));

        // Initalize interfaces
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        initialInterface = new JPanel(new BorderLayout());
        addActivityInterface = new JPanel(new GridLayout(2, 1));
        searchActivityInterface = new JPanel();

        // Set close option
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Add menu bar
        addMenuBar();

        // Create interfaces
        createInitalInterface();
        createAddInterface();

        // Add interfaces
        mainPanel.add(initialInterface, "INITIAL");
        mainPanel.add(addActivityInterface, "ADD");
        mainPanel.add(searchActivityInterface, "SEARCH");

        // Show inital interface
        add(mainPanel, BorderLayout.CENTER);
        cardLayout.show(mainPanel, "INITIAL");

        setVisible(true);;
    }

    private void addMenuBar()
    {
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
    }

    private void createInitalInterface()
    {
        // Add padding to sides
        JPanel leftPadding = new JPanel();
        JPanel rightPadding = new JPanel();
        JPanel bottomPadding = new JPanel();
        initialInterface.add(leftPadding, BorderLayout.WEST);
        initialInterface.add(rightPadding, BorderLayout.EAST);
        initialInterface.add(bottomPadding, BorderLayout.SOUTH);

        // Create welcome and instruction labels
        JLabel welcomeMessage = new JLabel("Welcome to DayPlanner.");
        JLabel instructionMessage = new JLabel("<html>" + "Choose a command from the \"Commands\" menu above for adding an activity, searching activities, or quitting the program." + "</body></html>");
        
        // Create container
        JPanel landingMessage = new JPanel(new GridLayout(4, 1));
        JPanel landingMessagePadding1 = new JPanel();
        JPanel landingMessagePadding2 = new JPanel();
        landingMessage.add(landingMessagePadding1);
        landingMessage.add(welcomeMessage);
        landingMessage.add(instructionMessage);
        landingMessage.add(landingMessagePadding2);
        initialInterface.add(landingMessage, BorderLayout.CENTER);
    }

    private void createAddInterface()
    {
        // Parition top and bottom halves
        JPanel topPartition = new JPanel();
        JPanel outputPanel = new JPanel(new BorderLayout());
        addActivityInterface.add(topPartition);

        // Add output field
        JLabel outputHeading = new JLabel("Messages:");
        JTextArea outputField = new JTextArea();
        outputPanel.add(outputHeading, BorderLayout.NORTH);
        outputPanel.add(outputField, BorderLayout.CENTER);
        outputPanel.setSize(new Dimension(400, 400));
        addActivityInterface.add(outputPanel);
    }

    private class AddListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            cardLayout.show(mainPanel, "ADD");
        }
    }

    private class SearchListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            cardLayout.show(mainPanel, "SEARCH");
        }
    }

    private class QuitListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            System.exit(0);
        }
    }
}