package dayplanner;

/**
 * Represents a time containing the year, month, day, hour, and minute. Checks if times are valid according to leap years and days of the month.
 * @author Jamie Boseley
 * @since 2026-11-28
 * @version 2.0 
 */
public class Time implements Comparable
{
    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;

    /**
     * Constructs a time defaulting to 0000-01-01, 00:00
     */
    public Time()
    {
        year = 0;
        month = 1;
        day = 1;
        hour = 0;
        minute = 0;
    }

    /**
     * Constructs a time at a specified period.
     * @param year as a Integer
     * @param month as a Integer
     * @param day as a Integer
     * @param hour as a Integer
     * @param minute as a Integer
     */
    public Time(int year, int month, int day, int hour, int minute) throws InvalidTimeException
    {
        if (isValid(year, month, day, hour, minute))
        {
            this.year = year;
            this.month = month;
            this.day = day;
            this.hour = hour;
            this.minute = minute;
        }
        else throw new InvalidTimeException("Time provided is not a valid date.");

    }

    /**
     * Constructs a time from a copy of another Time object
     * @param otherTime as a Time
     */
    public Time(Time otherTime) throws InvalidTimeException
    {
        // Copies a time object to a new object
        if (otherTime == null) throw new InvalidTimeException("Time can not be made from a NULL time.");
        else
        {
            this.year = otherTime.year;
            this.month = otherTime.month;
            this.day = otherTime.day;
            this.hour = otherTime.hour;
            this.minute = otherTime.minute;
        }
    }

    /**
     * Sets the year of a time.
     * @param year as a int
     */  
    public void setYear(int year) throws InvalidTimeException
    {
        if (!isValid(year, this.month, this.day, this.hour, this.minute)) throw new InvalidTimeException("Year provided would create an invalid time.");
        else this.year = year;
    }

    /**
     * Sets the month of a time.
     * @param month as a int
     */  
    public void setMonth(int month) throws InvalidTimeException
    {
        if (!isValid(this.year, month, this.day, this.hour, this.minute)) throw new InvalidTimeException("Month provided would create an invalid time.");
        else this.month = month;
    }

    /**
     * Sets the day of a time.
     * @param day as a int
     */  
    public void setDay(int day) throws InvalidTimeException
    {
        if (!isValid(this.year, this.month, day, this.hour, this.minute)) throw new InvalidTimeException("Day provided would create an invalid time.");
        else this.day = day;
    }

    /**
     * Sets the hour of a time.
     * @param hour as a int
     */  
    public void setHour(int hour) throws InvalidTimeException
    {
        if (!isValid(this.year, this.month, this.day, hour, this.minute)) throw new InvalidTimeException("Hours provided would create an invalid time.");
        else this.hour = hour;
    }

    /**
     * Sets the minutes of a time.
     * @param minute as a int
     */  
    public void setMinutes(int minute) throws InvalidTimeException
    {
        if (!isValid(this.year, this.month, this.day, this.hour, minute)) throw new InvalidTimeException("Minutes provided would create an invalid time.");
        else this.minute = minute;
    }

    /**
     * Returns the year of a time.
     * @return An int containing the year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns the month of a time.
     * @return An int containing the month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Returns the day of a time.
     * @return An int containing the day
     */
    public int getDay()
    {
        return day;
    }

    /**
     * Returns the hour of a time.
     * @return An int containing the hour
     */
    public int getHour()
    {
        return hour;
    }

    /**
     * Returns the minutes of a time.
     * @return An int containing the minutes
     */
    public int getMinutes()
    {
        return minute;
    }

    /**
     * Checks if a given time is a valid point in time
     * Precondition: Year must be greater than or equal to zero, day must be greater than or equal to one, month must be between 1-12, hour must be between 0-23, minute must be between 0-59
     * @param year as a Integer
     * @param month as a Integer
     * @param day as a Integer
     * @param hour as a Integer
     * @param minute as a Integer
     * @return A boolean value signifying if a time is valid accounting for a leap year
     */
    private boolean isValid(int year, int month, int day, int hour, int minute)
    {
        // Check if month, hour, and minute are valid
        if (year < 0 || day < 1 || month < 1 || month > 12 || hour < 0 || hour > 23 || minute < 0 || minute > 59)
        {
            return false;
        }

        // Check day is valid including leap year condition
        if (month == 2) // Check February
        {
            if (isLeapYear(year))
            {
                if (day > 29) return false;
            }
            else
            {
                if (day > 28) return false;
            }
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) // Check April, June, September, November
        {
            if (day > 30) return false;
        }
        else // Check the rest of the months
        {
            if (day > 31) return false;
        }

        return true;
    }

    /**
     * Checks if a given year is a leap year
     * @param year as a Integer
     * @return A boolean value signifying if a year is a leap year
     */
    private boolean isLeapYear(int year)
    {
        if (year % 4 == 0)
        {
            if (year % 100 != 0 || year % 400 == 0)
            {
                return true;
            }
        }

        return false;
    }

    /**
     * Compares two times to see which is before the other
     * @param other as an Object
     * @return A integer signfying the difference between the two times.
     */
    @Override
    public int compareTo(Object other) throws ClassCastException, NullPointerException
    {
        // Check if object is null
        if (other == null)
        {
            throw new NullPointerException("Time can not be compared with a NULL time.");
        }

        // Check if object is compatible for downcasting
        if (!(other instanceof Time))
        {
            throw new ClassCastException("Time can not be compared with an object that is not a Time.");
        }

        // Downcast
        Time otherTime = (Time)other;

        // Compare year first then move down the list to minute if all other are equal
        if (year != otherTime.year) return year - otherTime.year;
        else if (month != otherTime.month) return month - otherTime.month;
        else if (day != otherTime.day) return day - otherTime.day;
        else if (hour != otherTime.hour) return hour - otherTime.hour;
        else return minute - otherTime.minute;
    }

    /** 
     * Compares two time objects to see if they are equal
     * Precondition: otherObject can not be null
     * @param otherObject as an Object
     * @return A boolean value signifying if the two times are equal
     */
    @Override
    public boolean equals(Object otherObject)
    {
        // Properly overrides equals method
        if (otherObject == null) return false;
        else if (getClass() != otherObject.getClass()) return false;
        else
        {
            Time otherTime = (Time)otherObject;
            return (year == otherTime.year && month == otherTime.month && day == otherTime.day && hour == otherTime.hour && minute == otherTime.minute);
        }
        
    }

    /** 
     * Parse a formatted String to create a new Time object
     * Precondition: String can not be null
     * @param inputString as a String
     * @return A new initialized Time object
     */    
    public static Time parse(String inputString) throws InvalidTimeException
    {
        // Check for null string
        if (inputString == null) throw new InvalidTimeException("Time string cannot be NULL.");

        // Split the date and time
        String[] dateTime = inputString.split(",");

        // Split the date
        String[] date = dateTime[0].trim().split("/");

        // Get date values
        int year = Integer.parseInt(date[0].trim());
        int month = Integer.parseInt(date[1].trim());
        int day = Integer.parseInt(date[2].trim());

        // Split the time
        String[] time = dateTime[1].trim().split(":");

        // Get time values
        int hour = Integer.parseInt(time[0].trim());
        int minute = Integer.parseInt(time[1].trim());

        return new Time(year, month, day, hour, minute);
    }

    /** 
     * Gets a time object from user input string.
     * @param timeString as a String
     * @return A new initialized Time object
     */   
    public static Time getTime(String timeString) throws InvalidTimeException
    {
        // Chech for null string
        if (timeString == null) throw new InvalidTimeException("Time string cannot be NULL.");

        // Split date and time
        String[] timeSplit = timeString.split(",");
        if (timeSplit.length != 2)
        {
            throw new InvalidTimeException("Invalid time format. Expected: <year/month/day, hour:minute>.");
        }
        String dateString = timeSplit[0].trim();
        String hmString = timeSplit[1].trim();

        // Split date and time string
        String[] dateSplit = dateString.split("/");
        String[] hmSplit = hmString.split(":");
        if (dateSplit.length != 3 || hmSplit.length != 2)
        {
            throw new InvalidTimeException("Invalid time format. Expected: <year/month/day, hour:minute>.");
        }

        // Parse values
        int year; int month; int day; int hour; int minute;
        if (dateSplit[0].trim().matches("[0-9]+") && dateSplit[1].trim().matches("[0-9]+") && dateSplit[2].trim().matches("[0-9]+") && hmSplit[0].trim().matches("[0-9]+") && hmSplit[1].trim().matches("[0-9]+"))
        {
            year = Integer.parseInt(dateSplit[0].trim());
            month = Integer.parseInt(dateSplit[1].trim());
            day = Integer.parseInt(dateSplit[2].trim());
            hour = Integer.parseInt(hmSplit[0].trim());
            minute = Integer.parseInt(hmSplit[1].trim());
        }
        else
        {
            throw new InvalidTimeException("Invalid time format. Expected: <year/month/day, hour:minute>.");
        }

        // Create time instance
        Time time = new Time(year, month, day, hour, minute);

        return time;
    }


    /**
     * Converts a time to a formatted string
     * @return A String containing the formatted time
     */
    @Override
    public String toString()
    {
        return String.format("%04d/%02d/%02d, %02d:%02d", year, month, day, hour, minute);
    }
}