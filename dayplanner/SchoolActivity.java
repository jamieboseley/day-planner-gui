package dayplanner;

/**
 * Represents an activity that is completed at school. Tracks title, start times, end times, and comments for each activity.
 * @author Jamie Boseley
 * @since 2026-11-28
 * @version 3.0 
 */

public class SchoolActivity extends Activity 
{
    /**
     * Constructs a school activity initialized with specific parameters.
     * @param title as a String
     * @param startTime as a Time
     * @param endTime as a Time
     * @param comment as a String
     */
    public SchoolActivity(String title, Time startTime, Time endTime, String comment) throws InvalidActivityException
    {
        super(title, startTime, endTime, comment);
    }

    /**
     * Constructs a school activity from another school activity.
     * @param otherSchoolActivity as a SchoolActivity
     */
    public SchoolActivity(SchoolActivity otherSchoolActivity) throws InvalidActivityException
    {
        super(otherSchoolActivity);
    }

    /**
     * Converts a school activity into a formatted string for file output.
     * @return A String containing the formatted activity
     */
    @Override 
    public String toSaveString()
    {
        return "type = \"school\"\n" + super.toSaveString();
    }
}