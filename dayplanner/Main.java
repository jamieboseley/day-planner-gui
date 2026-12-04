  package dayplanner;
  
  public class Main 
  {
    public static void main(String[] args)
    {
        // Get file path
        String filename = null;
        if (args.length == 0) // No file path was entered
        {
            System.err.println("Error: Please specify a file for I/O.");
            System.exit(1);
        }
        else
        {
            filename = args[0];
        }

        // Create the GUI
        UserInterface graphicUserInterface = new UserInterface(filename);
    }
  }