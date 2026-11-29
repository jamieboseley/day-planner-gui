/**
 * Represents an activity that is completed at home. Tracks title, start times, end times, and comments for each activity.
 * @author Jamie Boseley
 * @since 2026-11-29
 * @version 3.0 
 */
public class HomeActivity extends Activity
{
    /**
     * Constructs a home activity initialized with specific parameters.
     * @param title as a String
     * @param startTime as a Time
     * @param endTime as a Time
     * @param comment as a String
     */
    public HomeActivity(String title, Time startTime, Time endTime, String comment) throws InvalidActivityException
    {
        super(title, startTime, endTime, comment);
    }

    /** 
     * Checks if two home activities are equal.
     * @param otherObject as an Object
     * @return A boolean signifying whether the two home activities are equal
     */
    @Override 
    public boolean equals(Object otherObject)
    {
        if (otherObject == null) return false;
        else if (getClass() != otherObject.getClass()) return false;
        else
        {
            HomeActivity otherHomeActivity = (HomeActivity)otherObject;
            return super.equals(otherHomeActivity);
        }
    }

    /**
     * Converts a home activity into a formatted string for file output.
     * @return A String containing the formatted activity
     */
    @Override 
    public String toSaveString()
    {
        return "type = \"home\"\n" + super.toSaveString();
    }
}