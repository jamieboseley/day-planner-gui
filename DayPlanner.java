import java.util.ArrayList;
import java.util.HashMap;

/**
 * Represents a day planner that contains three categories of different activities in an ArrayList. 
 * These categories are home, school, and other activities. Activities can be added and searched.
 * Keyword search utilizes a HashMap function.
 * @author Jamie Boseley
 * @since 2026-11-30
 * @version 3.0
 */
public class DayPlanner
{
    private ArrayList<Activity> activities;
    private HashMap<String, ArrayList<Integer>> index;
    private int count;
    public static final int HOME = 0;
    public static final int SCHOOL = 1;
    public static final int OTHER = 2;

    /**
     * Constructs a new day planner.
     */
    public DayPlanner()
    {
        activities = new ArrayList<>();
        index = new HashMap<String, ArrayList<Integer>>();
        count = 0;
    }

    /**
     * Adds an activity to the day planner.
     * @param activityToAdd as an Activity
     */
    public void addActivity(Activity activityToAdd) throws InvalidActivityException
    {
        if (activityToAdd == null) throw new InvalidActivityException("Activity must not be null in the DayPlanner.");

        // Insert into array list
        activities.add(activityToAdd);
        addKeywords(activityToAdd.getTitle(), count++);
    }

    /**
     * Wrapper function to add an activity's title words to the keyword map.
     * @param title as a String
     * @param i as a int
     */    
    private void addKeywords(String title, int i)
    {
        
        // Split the words from the title
        String words[] = title.toLowerCase().split(" ");

        // Iterate through each word
        for (String word : words)
        {
            
            // If map contains keyword, add activities index
            if (index.containsKey(word)) index.get(word).add(i);

            // If map doesn't contain keyword, add to the map
            else
            {
                ArrayList<Integer> positions = new ArrayList<>();
                positions.add(i);
                index.put(word, positions);
            }
        }
    }

    /**
     * Performs a search on a specified activity array by calling the search wrapper functions and printing results that match the criteria.
     * @param activityType as an int
     * @param keywords as a String
     * @param searchStart as a Time
     * @param searchEnd as a Time
     * @return A boolean value representing the result of the search
     */
    public boolean search(int activityType, String keywords, Time searchStart, Time searchEnd)
    {
        boolean found = false;

        // Set default activity type
        if (activityType != HOME && activityType != SCHOOL && activityType != OTHER) activityType = -1;

        // If no keywords are presented, search all activities
        if (keywords.trim().isEmpty())
        {
            // Iterate through each activity
            for (Activity activity : activities)
            {
                // Print the activites that match the criteria
                if (matchType(activity, activityType) && matchTimePeriod(activity.getStartTime(), activity.getEndTime(), searchStart, searchEnd))
                {
                    System.out.println(activity.toString());
                    System.out.println(); // Add spacing between activites

                    found = true; // Update whether an activity was found within the criteria
                }
            }
        }

        // Search using keywords
        else
        {
            // Split the keywords
            String[] splitKeywords = keywords.trim().toLowerCase().split(" ");
            
            ArrayList<Integer> indices = new ArrayList<>();

            // Get indices of the first keyword
            if (index.containsKey(splitKeywords[0]))
            {
                indices.addAll(index.get(splitKeywords[0]));
            }

            // Compare with indices of the rest of the keywords
            for (int i = 1; i < splitKeywords.length; i++)
            {
                if (index.containsKey(splitKeywords[i]))
                {
                    // Repeatedly take intersection of all indices
                    indices.retainAll(index.get(splitKeywords[i]));
                }
                else
                {
                    // Exit loop early if a keyword has no indices
                    found = false;
                    indices.clear();
                    return found;
                }
            }
            
            // Iterate through each index for the activities that contain the keywords
            for (int i : indices)
            {
                // Print the activites that match all the criteria
                if (matchType(activities.get(i), activityType) && matchTimePeriod(activities.get(i).getStartTime(), activities.get(i).getEndTime(), searchStart, searchEnd))
                {
                    System.out.println(activities.get(i).toString());
                    System.out.println(); // Add spacing between activites

                    found = true; // Update whether an activity was found within the criteria
                }
            }            
        }

        return found;
    }

    /**
     * Wrapper function to test whether activity type is equal to a specified type.
     * @param activity as a Activity
     * @param activityType as a int
     * @return A boolean value representing a match
     */
    private boolean matchType(Activity activity, int activityType)
    {
        if (activityType == HOME) return activity instanceof HomeActivity;
        else if (activityType == SCHOOL) return activity instanceof SchoolActivity;
        else if (activityType == OTHER) return activity instanceof OtherActivity;
        else return true; // If activity type is not specified, all types are a match
    }

    /**
     * Wrapper function search an activity based on if the start and end time lie in the specified interval.
     * Precondition: If no times are provided, every activity is a match.
     * @param startTime as a Time
     * @param endTime as a Time
     * @param searchStart as a Time
     * @param searchEnd as a Time
     * @return A boolean value representing a match
     */
    private boolean matchTimePeriod(Time startTime, Time endTime, Time searchStart, Time searchEnd)
    {
        // If both times are empty, all time periods match
        if (searchStart == null && searchEnd == null) return true;

        // If the start time is empty, only compare the ending time
        else if (searchStart == null)
        {
            if (endTime.compareTo(searchEnd) > 0) return false; // Returns false if difference in time is greater than zero
            
        }

        // If the end time is empty, only compare the starting time
        else if (searchEnd == null)
        {
            if (startTime.compareTo(searchStart) < 0) return false; // Returns false if difference in time is less than zero
        }

        // If the start time is too early or the end time is too late return false
        else if (startTime.compareTo(searchStart) < 0 || endTime.compareTo(searchEnd) > 0) return false;

        return true;
    }

    /**
     * Converts all acitivites in a day planner into a formatted string for file output.
     * @return A String containing the formatted activities
     */
    public String toSaveString()
    {
        String output = "";

        // Iterate through each activity to convert it to a string
        for (Activity activity : activities)
        {
            // Cast and convert to string
            if (activity instanceof HomeActivity) output = output + ((HomeActivity)activity).toSaveString() + "\n";
            else if (activity instanceof SchoolActivity) output = output + ((SchoolActivity)activity).toSaveString() + "\n";
            else output = output + ((OtherActivity)activity).toSaveString() + "\n";
        }

        return output;
    }
}