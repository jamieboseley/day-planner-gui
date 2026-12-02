import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.JComboBox;
import java.awt.Component;

import java.awt.CardLayout;

public class UserInterface extends JFrame
{
    // Dimensions in pixels
    public static final int WIDTH = 500; // TODO: Change dimensions?
    public static final int HEIGHT = 600;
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
        addActivityInterface = new JPanel(new BorderLayout());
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
        JPanel topPartition = new JPanel(new BorderLayout());
        JPanel outputPanel = new JPanel(new BorderLayout());

        // Create input field
        JPanel masterInputPanel = new JPanel(new BorderLayout());
        JPanel inputFieldPanel = new JPanel();
        inputFieldPanel.setLayout(new BoxLayout(inputFieldPanel, BoxLayout.Y_AXIS));

        // Create prompt label
        JLabel addPromptLabel = new JLabel("Adding an activity:");
        masterInputPanel.add(addPromptLabel, BorderLayout.NORTH);

        // Add padding to input panel
        JPanel leftPadding = new JPanel();
        masterInputPanel.add(leftPadding, BorderLayout.WEST);

        // Create and add type panel for input field
        JPanel typePanel = new JPanel(new BorderLayout());
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        String[] options = {"Home", "School", "Other"};
        JComboBox<String> typeOptions = new JComboBox<>(options);
        typePanel.add(typeLabel, BorderLayout.WEST);
        typePanel.add(typeOptions, BorderLayout.CENTER);
        inputFieldPanel.add(typePanel);

        // Create and add title panel for input field
        JPanel titlePanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        JTextField titleField = new JTextField();
        titlePanel.add(titleLabel, BorderLayout.WEST);
        titlePanel.add(titleField, BorderLayout.CENTER);
        inputFieldPanel.add(titlePanel);

        // Create and add start time panel for input field
        JPanel startTimePanel = new JPanel(new GridLayout(2, 1));
        JLabel startTimeLabel = new JLabel("Starting time (year, month, day, hour, minute):");
        JTextField startTimeField = new JTextField();
        startTimePanel.add(startTimeLabel);
        startTimePanel.add(startTimeField);
        inputFieldPanel.add(startTimePanel);

        // Create and add end time panel for input field
        JPanel endTimePanel = new JPanel(new GridLayout(2, 1));
        JLabel endTimeLabel = new JLabel("Ending time (year, month, day, hour, minute):");
        JTextField endTimeField = new JTextField();
        endTimePanel.add(endTimeLabel);
        endTimePanel.add(endTimeField);
        inputFieldPanel.add(endTimePanel);

        // Create and add comment panel for input field
        JPanel commentPanel = new JPanel(new BorderLayout());
        JLabel commentLabel = new JLabel("Comment:");
        commentLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        JTextField commentField = new JTextField();
        commentPanel.add(commentLabel, BorderLayout.WEST);
        commentPanel.add(commentField, BorderLayout.CENTER);
        inputFieldPanel.add(commentPanel);
        
        // Create and add location panel for input field
        JPanel locationPanel = new JPanel(new BorderLayout());
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        JTextField locationField = new JTextField();
        locationPanel.add(locationLabel, BorderLayout.WEST);
        locationPanel.add(locationField, BorderLayout.CENTER);
        inputFieldPanel.add(locationPanel);

        // Add control panel
        JPanel controlPanel = new JPanel(new BorderLayout());
        JButton resetButton = new JButton("Reset");
        JButton addButton = new JButton("Add");
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);        
        buttonPanel.add(resetButton);
        buttonPanel.add(Box.createVerticalStrut(40));
        buttonPanel.add(addButton);
        controlPanel.add(buttonPanel);


        // Add output field
        JLabel outputHeading = new JLabel("Messages:");
        JTextArea outputField = new JTextArea();
        outputField.setEditable(false);
        outputPanel.add(outputHeading, BorderLayout.NORTH);
        outputPanel.add(outputField, BorderLayout.CENTER);

        // Set border around edges
        addActivityInterface.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        masterInputPanel.add(inputFieldPanel, BorderLayout.CENTER);
        topPartition.add(masterInputPanel, BorderLayout.CENTER);
        topPartition.add(controlPanel, BorderLayout.EAST);
        addActivityInterface.add(topPartition, BorderLayout.NORTH);
        addActivityInterface.add(outputPanel, BorderLayout.CENTER);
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