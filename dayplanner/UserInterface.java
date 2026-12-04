package dayplanner;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.event.*;

/**
 * Provides the graphical user interface for the DayPlanner application. Allows activities to be added, searched, and saved.
 * @author Jamie Boseley
 * @since 2026-12-04
 * @version 1.0 
 */
public class UserInterface extends JFrame
{
    // Dimensions in pixels
    public static final int WIDTH = 600;
    public static final int HEIGHT = 500;

    // File path
    public final String filePath;

    // Interfaces
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel initialInterface;
    private JPanel addActivityInterface;
    private JPanel searchActivityInterface;

    // Add interface components that need to be interact with listeners
    JComboBox<String> typeOptions;
    JTextField titleField;
    JTextField startTimeField;
    JTextField endTimeField;
    JTextField commentField;
    JTextField locationField;
    JPanel locationPanel;
    JTextArea outputField;

    // Search interface components that need to interact with listeners
    JComboBox<String> typeSearchOptions;
    JTextField titleSearchField;
    JTextField startTimeSearchField;
    JTextField endTimeSearchField;
    JTextArea searchResultField;

    // Day Planner
    private DayPlanner planner;
    
    /**
     * Constructs the GUI with welcome, add activity, and search activity interfaces.
     * @param filename as a String
     */
    public UserInterface(String filename)
    {
        // Create JFrame with title
        super("DayPlanner");
        setSize(new Dimension(WIDTH, HEIGHT));

        // Set file path
        this.filePath = "data/" + filename + ".txt";
    
        // Create window listener
        addWindowListener(new SaveOnExitListener());

        // Initialize day planner
        planner = new DayPlanner();

        // Load data
        readFile();

        // Initalize interfaces
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        initialInterface = new JPanel(new BorderLayout());
        addActivityInterface = new JPanel(new BorderLayout());
        searchActivityInterface = new JPanel(new BorderLayout());

        // Set close option
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Add menu bar
        addMenuBar();

        // Create interfaces
        createInitalInterface();
        createAddInterface();
        createSearchInterface();

        // Add interfaces
        mainPanel.add(initialInterface, "INITIAL");
        mainPanel.add(addActivityInterface, "ADD");
        mainPanel.add(searchActivityInterface, "SEARCH");

        // Show inital interface
        add(mainPanel, BorderLayout.CENTER);
        cardLayout.show(mainPanel, "INITIAL");

        setVisible(true);
    }

    /**
     * Creates menu bar for the JFrame in GUI.
     */
    private void addMenuBar()
    {
        // Create menu & menu items
        JMenuBar topMenuBar = new JMenuBar();
        JMenu topMenu = new JMenu("Commands");
        JMenuItem addChoice = new JMenuItem("Add");
        JMenuItem searchChoice = new JMenuItem("Search");
        JMenuItem quitChoice = new JMenuItem("Quit");

        // Create action listeners
        addChoice.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                cardLayout.show(mainPanel, "ADD");
            }
        });
        searchChoice.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                cardLayout.show(mainPanel, "SEARCH");
            }
        });
        quitChoice.addActionListener(new QuitButtonListener());

        // Add to menu and add to menubar
        topMenu.add(addChoice);
        topMenu.add(searchChoice);
        topMenu.add(quitChoice);
        topMenuBar.add(topMenu);

        // Set menu to top bar
        setJMenuBar(topMenuBar);
    }

    /**
     * Creates the welcome interface for the GUI.
     */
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

    /**
     * Creates the add interface for the GUI.
     */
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
        masterInputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create and add type panel for input field
        JPanel typePanel = new JPanel(new BorderLayout());
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        String[] options = {"Home", "School", "Other"};
        typeOptions = new JComboBox<>(options);
        typeOptions.setSelectedIndex(0);
        typePanel.add(typeLabel, BorderLayout.WEST);
        typePanel.add(typeOptions, BorderLayout.CENTER);
        inputFieldPanel.add(typePanel);
        inputFieldPanel.add(Box.createVerticalStrut(10));

        // Create and add title panel for input field
        JPanel titlePanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        titleField = new JTextField();
        titlePanel.add(titleLabel, BorderLayout.WEST);
        titlePanel.add(titleField, BorderLayout.CENTER);
        inputFieldPanel.add(titlePanel);
        inputFieldPanel.add(Box.createVerticalStrut(10));


        // Create and add start time panel for input field
        JPanel startTimePanel = new JPanel(new GridLayout(2, 1));
        JLabel startTimeLabel = new JLabel("Starting time (year/month/day, hour:minute):");
        startTimeField = new JTextField();
        startTimePanel.add(startTimeLabel);
        startTimePanel.add(startTimeField);
        inputFieldPanel.add(startTimePanel);
        inputFieldPanel.add(Box.createVerticalStrut(10));


        // Create and add end time panel for input field
        JPanel endTimePanel = new JPanel(new GridLayout(2, 1));
        JLabel endTimeLabel = new JLabel("Ending time (year/month/day, hour:minute):");
        endTimeField = new JTextField();
        endTimePanel.add(endTimeLabel);
        endTimePanel.add(endTimeField);
        inputFieldPanel.add(endTimePanel);
        inputFieldPanel.add(Box.createVerticalStrut(10));

        // Create and add comment panel for input field
        JPanel commentPanel = new JPanel(new BorderLayout());
        JLabel commentLabel = new JLabel("Comment:");
        commentLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        commentField = new JTextField();
        commentPanel.add(commentLabel, BorderLayout.WEST);
        commentPanel.add(commentField, BorderLayout.CENTER);
        inputFieldPanel.add(commentPanel);
        inputFieldPanel.add(Box.createVerticalStrut(10));
        
        // Create and add location panel for input field
        locationPanel = new JPanel(new BorderLayout());
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        locationField = new JTextField();
        locationPanel.add(locationLabel, BorderLayout.WEST);
        locationPanel.add(locationField, BorderLayout.CENTER);
        locationPanel.setVisible(false); // Start not visible
        inputFieldPanel.add(locationPanel);

        // Listener after initalization
        typeOptions.addActionListener(new TypeListener());

        // Add control panel
        JPanel controlPanel = new JPanel(new BorderLayout());
        JButton resetButton = new JButton("Reset");
        JButton addButton = new JButton("Add");
        addButton.addActionListener(new AddButtonListener());
        controlPanel.setPreferredSize(new Dimension(120, 0));
        resetButton.addActionListener(new ResetButtonListener());
        Dimension buttonSize = new Dimension(80, 30);
        resetButton.setPreferredSize(buttonSize);
        resetButton.setMinimumSize(buttonSize);
        resetButton.setMaximumSize(buttonSize);
        addButton.setPreferredSize(buttonSize);
        addButton.setMinimumSize(buttonSize);
        addButton.setMaximumSize(buttonSize);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(resetButton);
        buttonPanel.add(Box.createVerticalStrut(40));
        buttonPanel.add(addButton);
        buttonPanel.add(Box.createVerticalGlue());
        controlPanel.add(buttonPanel, BorderLayout.CENTER);


        // Add output field
        JLabel outputHeading = new JLabel("Messages:");
        outputField = new JTextArea();
        outputField.setEditable(false);
        JScrollPane scrolledOutputField = new JScrollPane(outputField);
        scrolledOutputField.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrolledOutputField.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        outputPanel.add(outputHeading, BorderLayout.NORTH);
        outputPanel.add(scrolledOutputField, BorderLayout.CENTER);

        // Set border around edges
        addActivityInterface.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        masterInputPanel.add(inputFieldPanel, BorderLayout.CENTER);
        topPartition.add(masterInputPanel, BorderLayout.CENTER);
        topPartition.add(controlPanel, BorderLayout.EAST);
        addActivityInterface.add(topPartition, BorderLayout.NORTH);
        addActivityInterface.add(outputPanel, BorderLayout.CENTER);
    }

    /**
     * Creates the search interface for the GUI.
     */
    private void createSearchInterface()
    {
        // Parition top and bottom halves
        JPanel topSearchPartition = new JPanel(new BorderLayout());
        JPanel resultsPanel = new JPanel(new BorderLayout());

        // Create input field
        JPanel masterSearchInputPanel = new JPanel(new BorderLayout());
        JPanel inputSearchFieldPanel = new JPanel();
        inputSearchFieldPanel.setLayout(new BoxLayout(inputSearchFieldPanel, BoxLayout.Y_AXIS));

        // Create prompt label
        JLabel addSearchPromptLabel = new JLabel("Searching activities:");
        masterSearchInputPanel.add(addSearchPromptLabel, BorderLayout.NORTH);

        // Add padding to input panel
        masterSearchInputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create and add type search panel for input field
        JPanel typeSearchPanel = new JPanel(new BorderLayout());
        JLabel typeSearchLabel = new JLabel("Type:");
        typeSearchLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        String[] searchOptions = {"", "Home", "School", "Other"};
        typeSearchOptions = new JComboBox<>(searchOptions);
        typeSearchOptions.setSelectedIndex(0);
        typeSearchPanel.add(typeSearchLabel, BorderLayout.WEST);
        typeSearchPanel.add(typeSearchOptions, BorderLayout.CENTER);
        inputSearchFieldPanel.add(typeSearchPanel);
        inputSearchFieldPanel.add(Box.createVerticalStrut(10));

        // Create and add title panel for input field
        JPanel titleSearchPanel = new JPanel(new BorderLayout());
        JLabel titleSearchLabel = new JLabel("Title:");
        titleSearchLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        titleSearchField = new JTextField();
        titleSearchPanel.add(titleSearchLabel, BorderLayout.WEST);
        titleSearchPanel.add(titleSearchField, BorderLayout.CENTER);
        inputSearchFieldPanel.add(titleSearchPanel);
        inputSearchFieldPanel.add(Box.createVerticalStrut(10));

        // Create and add start time panel for input field
        JPanel startTimeSearchPanel = new JPanel(new GridLayout(2, 1));
        JLabel startTimeSearchLabel = new JLabel("Starting time (year/month/day, hour:minute):");
        startTimeSearchField = new JTextField();
        startTimeSearchPanel.add(startTimeSearchLabel);
        startTimeSearchPanel.add(startTimeSearchField);
        inputSearchFieldPanel.add(startTimeSearchPanel);
        inputSearchFieldPanel.add(Box.createVerticalStrut(10));


        // Create and add end time panel for input field
        JPanel endTimeSearchPanel = new JPanel(new GridLayout(2, 1));
        JLabel endTimeSearchLabel = new JLabel("Ending time (year/month/day, hour:minute):");
        endTimeSearchField = new JTextField();
        endTimeSearchPanel.add(endTimeSearchLabel);
        endTimeSearchPanel.add(endTimeSearchField);
        inputSearchFieldPanel.add(endTimeSearchPanel);
        inputSearchFieldPanel.add(Box.createVerticalStrut(10)); 
        
        // Add control panel
        JPanel controlSearchPanel = new JPanel(new BorderLayout());
        JButton resetSearchButton = new JButton("Reset");
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new SearchButtonListener());
        controlSearchPanel.setPreferredSize(new Dimension(120, 0));
        resetSearchButton.addActionListener(new ResetSearchButtonListener());
        Dimension buttonSize = new Dimension(80, 30);
        resetSearchButton.setPreferredSize(buttonSize);
        resetSearchButton.setMinimumSize(buttonSize);
        resetSearchButton.setMaximumSize(buttonSize);
        searchButton.setPreferredSize(buttonSize);
        searchButton.setMinimumSize(buttonSize);
        searchButton.setMaximumSize(buttonSize);
        JPanel buttonSearchPanel = new JPanel();
        buttonSearchPanel.setLayout(new BoxLayout(buttonSearchPanel, BoxLayout.Y_AXIS));
        resetSearchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonSearchPanel.add(Box.createVerticalGlue());
        buttonSearchPanel.add(resetSearchButton);
        buttonSearchPanel.add(Box.createVerticalStrut(40));
        buttonSearchPanel.add(searchButton);
        buttonSearchPanel.add(Box.createVerticalGlue());
        controlSearchPanel.add(buttonSearchPanel, BorderLayout.CENTER);

        // Add search result field
        JLabel searchResultHeading = new JLabel("Search Results:");
        searchResultField = new JTextArea();
        searchResultField.setEditable(false);
        JScrollPane scrolledSearchResultField = new JScrollPane(searchResultField);
        scrolledSearchResultField.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrolledSearchResultField.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        resultsPanel.add(searchResultHeading, BorderLayout.NORTH);
        resultsPanel.add(scrolledSearchResultField, BorderLayout.CENTER);

        // Set border around edges
        searchActivityInterface.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        masterSearchInputPanel.add(inputSearchFieldPanel, BorderLayout.CENTER);
        topSearchPartition.add(masterSearchInputPanel, BorderLayout.CENTER);
        topSearchPartition.add(controlSearchPanel, BorderLayout.EAST);
        searchActivityInterface.add(topSearchPartition, BorderLayout.NORTH);
        searchActivityInterface.add(resultsPanel, BorderLayout.CENTER);
    }

    /**
     * Reads the file provided in the command line and loads exisiting activities into DayPlanner.
     */
    private void readFile()
    {
        // Try to open file
        Scanner fileReader = null;
        try
        {
            fileReader = new Scanner(new FileInputStream(filePath));
        }
        catch (FileNotFoundException e){}

        // Read input
        if (fileReader != null)
        {
            while (fileReader.hasNextLine())
            {
                // Read all the lines for one object
                String rawInput = fileReader.nextLine();
                String line = null;
                while (fileReader.hasNextLine())
                {
                    line = fileReader.nextLine();
                    if(line.trim().isEmpty()) break;
                    rawInput += line;
                }

                // Create object and add object
                try
                {
                    planner.addActivity(Activity.parse(rawInput));

                }
                catch (InvalidActivityException e)
                {
                    // Catch exception for null activity
                }
            }
            // Close file reader
            fileReader.close();        
        }
    }

    /**
     * Writes the current contents of the DayPlanner to the provided filename.
     */
    private void writeFile()
    {
        // Open file
        PrintWriter fileOutput = null;
        try
        {
            fileOutput = new PrintWriter(new FileOutputStream(filePath));
        }
        catch (FileNotFoundException e)
        {
            System.err.println("Error: A problem occured opening the file. Planner can not be saved.");
            System.exit(1);
        }

        // Print each activity
        fileOutput.print(planner.toSaveString());
        fileOutput.close();
    }

    /**
     * Handles clicks on the exit button by saving DayPlanner to file before exit.
     */
    private class SaveOnExitListener extends WindowAdapter
    {
        /**
         * Saves contents of DayPlanner to file before exiting.
         * @param e as a WindowEvent
         */
        @Override 
        public void windowClosing(WindowEvent e)
        {
            writeFile();
            System.exit(0);
        }
    }

    /**
     * Handles clicks on the quit button in commands menu by saving DayPlanner to file before exit.
     */
    private class QuitButtonListener implements ActionListener
    {
        /**
         * Saves contents of DayPlanner to file before exiting.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            writeFile();
            System.exit(0);
        }
    }

    /**
     * Handles clicks on the reset button while an activity is being created.
     */
    private class ResetButtonListener implements ActionListener
    {
        /**
         * Clears all fields on the interfaces and sets combo boxes to default index.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            // Clears all fields and sets default indexes
            typeOptions.setSelectedIndex(0);
            titleField.setText("");
            startTimeField.setText("");
            endTimeField.setText("");
            commentField.setText("");
            locationField.setText("");
            outputField.setText("");
        }
    }

    /**
     * Handles clicks on the add button while an activity is being created.
     */
    private class AddButtonListener implements ActionListener
    {
        /**
         * Attempts to create an activity and add it to day planner. Errors are written to the output field.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            // Clear output
            outputField.setText("");

            // Get all field values
            String type = String.valueOf(typeOptions.getSelectedItem());
            String title = titleField.getText();
            String startTimeString = startTimeField.getText();
            String endTimeString = endTimeField.getText();
            String comment = commentField.getText();
            String location = null;
            if (type.equals("Other")) 
            {
                location = locationField.getText();
            }

            // Attempt to create time
            Time startTime = null; Time endTime = null;
            try
            {
                startTime = Time.getTime(startTimeString);
                endTime = Time.getTime(endTimeString);
            }
            catch (InvalidTimeException timeExceptionThrown)
            {
                outputField.setText(timeExceptionThrown.getMessage());
                return;
            }
            
            
            // Attempt to create new activity
            Activity activityToAdd = null;
            try
            {
                if (type.equals("Home")) activityToAdd = new HomeActivity(title, startTime, endTime, comment);
                else if (type.equals("School")) activityToAdd = new SchoolActivity(title, startTime, endTime, comment);
                else activityToAdd = new OtherActivity(title, startTime, endTime, comment, location);
            }
            catch (InvalidActivityException activityExceptionThrown)
            {
                outputField.setText(activityExceptionThrown.getMessage());
                return;
            }

            // Attempt to add activity to day planner
            try
            {
                planner.addActivity(activityToAdd);
            }
            catch (InvalidActivityException plannerExceptionThrown)
            {
                outputField.setText(plannerExceptionThrown.getMessage());
                return;
            }

            // Activity was successfully added to planner
            outputField.setText("Activity was succesfully added to planner!");
        }
    }

    /**
     * Handles when an option is selected in the type combo box.
     */
    private class TypeListener implements ActionListener
    {
        /**
         * Sets the location field visible if the activity type is other. Otherwise make invisible.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            // Check whether other location is selected
            int i = typeOptions.getSelectedIndex();

            if (i == 2) locationPanel.setVisible(true);
            else locationPanel.setVisible(false);
            
        }
    }

    /**
     * Handles when reset button is clicked when search is being made.
     */
    private class ResetSearchButtonListener implements ActionListener
    {
        /**
         * Clears all fields on the interfaces and sets combo boxes to default index.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            // Clears all fields and sets default indexes
            typeSearchOptions.setSelectedIndex(0);
            titleSearchField.setText("");
            startTimeSearchField.setText("");
            endTimeSearchField.setText(""); 
            searchResultField.setText("");
        }
    }

    /**
     * Handles when the search button is clicked in the search interface
     */
    private class SearchButtonListener implements ActionListener
    {
        /**
         * Performs search on DayPlanner with given input from fields and displays results. Error messages are also displayed in the output field.
         * @param e as an ActionEvent
         */
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            // Clear output
            searchResultField.setText("");

            // Get all field values
            String searchType = String.valueOf(typeSearchOptions.getSelectedItem());
            String searchTitle = titleSearchField.getText();
            String searchStartTimeString = startTimeSearchField.getText();
            String searchEndTimeString = endTimeSearchField.getText();

            // Get times if applicable
            Time startSearchTime = null; Time endSearchTime = null;
            if (searchStartTimeString.isBlank() == false)
            {
                try
                {
                    startSearchTime = Time.getTime(searchStartTimeString);
                }
                catch (InvalidTimeException timeExceptionThrown)
                {
                    searchResultField.setText(timeExceptionThrown.getMessage());
                    return;
                }
            }
            if (searchEndTimeString.isBlank() == false)
            {
                try
                {
                    endSearchTime = Time.getTime(searchEndTimeString);
                }
                catch (InvalidTimeException timeExceptionThrown)
                {
                    searchResultField.setText(timeExceptionThrown.getMessage());
                    return;
                }
            }

            // Compare start and end times
            if (startSearchTime != null && endSearchTime != null)
            {
                if (startSearchTime.compareTo(endSearchTime) >= 0)
                {
                    searchResultField.setText("Search start time must be before search end time.");
                    return;
                }
            }

            // Perform search
            String searchResults = planner.search(searchType, searchTitle, startSearchTime, endSearchTime);
            searchResultField.setText(searchResults);
        }
    }
}