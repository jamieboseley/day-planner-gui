package dayplanner;

/**
 * Represents an activity that is completed at various locations. Tracks title, start times, end times, comments, and locations for each activity.
 * @author Jamie Boseley
 * @since 2026-11-29
 * @version 3.0 
 */
public class OtherActivity extends Activity
{
    private String location;

    /**
     * Constructs an other activity initialized with specific parameters.
     * @param title as a String
     * @param startTime as a Time
     * @param endTime as a Time
     * @param comment as a String
     * @param location as a String
     */
    public OtherActivity(String title, Time startTime, Time endTime, String comment, String location) throws InvalidActivityException
    {
        super(title, startTime, endTime, comment);
        setLocation(location);
    }

    /**
     * Constructs an other activity from another other activity.
     * @param otherOtherActivity as an OtherActivity
     */
    public OtherActivity(OtherActivity otherOtherActivity) throws InvalidActivityException
    {
        super(otherOtherActivity);
        this.location = otherOtherActivity.location;
    }

    /**
     * Sets the location of an activity.
     * @param location as a String
     */  
    public void setLocation(String location) throws InvalidActivityException
    {
        if (location == null || location.isBlank()) throw new InvalidActivityException("Location must be provided for an activity.");
        else this.location = location.trim();
    }
    
    /**
     * Returns the location of an other activity.
     * @return A String containing the location
     */    
    public String getLocation()
    {
        return location;
    }
    
    /** 
     * Checks if two other activities are equal.
     * @param otherObject as an Object
     * @return A boolean signifying whether the two other activities are equal
     */
    @Override 
    public boolean equals(Object otherObject)
    {
        if (otherObject == null) return false;
        else if (getClass() != otherObject.getClass()) return false;
        else
        {
            OtherActivity otherOtherActivity = (OtherActivity)otherObject;
            return super.equals(otherOtherActivity) && location.equals(otherOtherActivity.location);
        }
    }

    /**
     * Converts an other activity into a formatted string for file output.
     * @return A String containing the formatted activity
     */
    @Override 
    public String toSaveString()
    {
        return "type = \"other\"\n" + super.toSaveString() + "location = \"" + location + "\"\n";
    }

    /**
     * Converts an other activity into a readable formatted string.
     * @return A String containing the formatted other activity
     */
    @Override 
    public String toString()
    {
        return super.toString() + "\nLocation: " + location;
    }
    
}
