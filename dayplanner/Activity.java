package dayplanner;

import java.util.ArrayList;

/**
 * Represents a basic activity. Tracks title, start times, end times, and comments for each activity.
 * @author Jamie Boseley
 * @since 2026-11-29
 * @version 3.0 
 */
public abstract class Activity
{
    private String title;
    private Time startTime;
    private Time endTime;
    private String comment;

    /**
     * Constructs an activity initialized with specific parameters.
     * @param title as a String
     * @param startTime as a Time
     * @param endTime as a Time
     * @param comment as a String
     */
    public Activity(String title, Time startTime, Time endTime, String comment) throws InvalidActivityException
    {
        // Use mutator to validity check title
        setTitle(title);

        // Set start times and end times. Ensure start precedes end
        try
        {
            this.startTime = new Time(startTime);
            this.endTime = new Time(endTime);

            try
            {
                if (this.startTime.compareTo(this.endTime) > 0)
                {
                    throw new InvalidActivityException("Start time must precede end time.");
                }
            }   
            catch (ClassCastException e)
            {
                throw new InvalidActivityException(e.getMessage());
            }
            catch (NullPointerException e)
            {
                throw new InvalidActivityException(e.getMessage());
            }
        }
        catch (InvalidTimeException e)
        {
            throw new InvalidActivityException(e.getMessage());
        }
        
        // Handle optional comments
        setComment(comment);
    }

    /**
     * Constructs an activity from another activity.
     * @param otherActivity as an Activity
     */
    public Activity(Activity otherActivity) throws InvalidActivityException
    {
        // Check for null
        if (otherActivity == null) throw new InvalidActivityException("Cannot copy a null activity.");

        // Set title
        this.title = otherActivity.title;

        // Attempt to set time
        try
        {
            this.startTime = new Time(otherActivity.startTime);
            this.endTime = new Time(otherActivity.endTime);
        }
        catch (InvalidTimeException e)
        {
            throw new InvalidActivityException(e.getMessage());
        }

        this.comment = otherActivity.comment;
    }

    /**
     * Sets the title of an activity.
     * @param title as a String
     */    
    public void setTitle(String title) throws InvalidActivityException
    {
        if (title == null || title.isBlank()) throw new InvalidActivityException("Title must be provided for an activity.");
        else this.title = title.trim();
    }

    /**
     * Sets the start time of an activity.
     * @param startTime as a Time
     */    
    public void setStartTime(Time startTime) throws InvalidActivityException
    {
        try
        {
            Time newStartTime = new Time(startTime); // Creates a copy to avoid assigning to object if validation fails

            // Checks if start time precedes end time
            if (newStartTime.compareTo(this.endTime) > 0) throw new InvalidTimeException("Start time must precede end time for an activity.");

            // Assign after validity checks
            this.startTime = newStartTime;
        }
        catch (InvalidTimeException e)
        {
            throw new InvalidActivityException(e.getMessage());
        }
    }

    /**
     * Sets the end time of an activity.
     * @param endTime as a Time
     */    
    public void setEndTime(Time endTime) throws InvalidActivityException
    {
        try
        {
            Time newEndTime = new Time(endTime); // Creates a copy

            // Checks if end time proceeds start time
            if (newEndTime.compareTo(this.startTime) < 0) throw new InvalidTimeException("End time must proceed start time for an activity.");

            this.endTime = newEndTime;
        }
        catch (InvalidTimeException e)
        {
            throw new InvalidActivityException(e.getMessage());
        }    
    }    

    /**
     * Sets the comment of an activity.
     * @param comment as a String
     */  
    public void setComment(String comment)
    {
        if (comment == null) this.comment = "";
        else this.comment = comment;
    }

    /**
     * Returns the title of an activity.
     * @return A String containg a title
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Returns the start time of an activity.
     * @return A Time containing the start time
     */
    public Time getStartTime()
    {
        try
        {
            return new Time(this.startTime);
        }
        catch (InvalidTimeException e)
        {
            return null;
        }
    }

    /**
     * Returns the end time of an activity.
     * @return A time containing the end time
     */
    public Time getEndTime()
    {
        try
        {
            return new Time(this.endTime);
        }
        catch (InvalidTimeException e)
        {
            return null;
        }
    }

    /**
     * Returns the optional comment of an activity.
     * @return A String containing the comment
     */    
    public String getComment()
    {
        return comment;
    }

    /** 
     * Checks if two activities are equal.
     * @param otherObject as an Object
     * @return A boolean signifying whether the two activities are equal
     */
    @Override 
    public boolean equals(Object otherObject)
    {
        if (otherObject == null) return false;
        else if (getClass() != otherObject.getClass()) return false;
        else
        {
            Activity otherActivity = (Activity)otherObject;
            return (title.equals(otherActivity.title) && startTime.equals(otherActivity.startTime) && endTime.equals(otherActivity.endTime) && comment.equals(otherActivity.comment));
        }
    }

    /**
     * Converts an activity into a formatted string for file output.
     * @return A String containing the formatted activity
     */
    public String toSaveString()
    {
        return "title = \"" + title + "\"\nstart = \"" + startTime + "\"\nend = \"" + endTime + "\"\ncomment = \"" + comment + "\"" + "\n";
    }

    /**
     * Extracts a dayplanner from a formatted file. This method can assume a properly formatted
     * file is used.
     * @param inputString as a String
     * @return A String containing the formatted activity
     */
    public static Activity parse(String inputString) throws InvalidActivityException
    {
        // Split each line for the different properties
        String[] rawSplit = inputString.split("\""); // Each property is now at an odd index

        // Extract properties into ArrayList
        ArrayList<String> properties = new ArrayList<>();
        for (int i = 0; i < rawSplit.length; i++)
        {
            if (i % 2 != 0)
            {
                properties.add(rawSplit[i]);
            }
        }

        // Get properties
        String title = properties.get(1);
        String comment = "";
        try // Handle if comment was empty
        {
            comment = properties.get(4);
        }
        catch (IndexOutOfBoundsException e) {}

        // Parse time
        Time startTime = null;
        Time endTime = null;
        try
        {
            startTime = Time.parse(properties.get(2));
            endTime = Time.parse(properties.get(3));
        }
        catch (InvalidTimeException e) 
        {
            throw new InvalidActivityException(e.getMessage());
        }

        // Create activity
        if (properties.get(0).equals("home")) return new HomeActivity(title, startTime, endTime, comment);
        else if (properties.get(0).equals("school")) return new SchoolActivity(title, startTime, endTime, comment);
        else if (properties.get(0).equals("other")) return new OtherActivity(title, startTime, endTime, comment, properties.get(5));
        
        return null;
    }  

    /**
     * Converts an activity into a readable formatted string.
     * @return A String containing the formatted activity
     */
    @Override 
    public String toString()
    {
        return "Title: " + title + "\nStart Time: " + startTime + "\nEnd Time: " + endTime + "\nComment: " + comment;
    }
}