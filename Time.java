/**
 * Represents a time containing the year, month, day, hour, and minute. Checks if times are valid according to leap years and days of the month.
 * @author Jamie Boseley
 * @since 2026-11-28
 * @version 2.0 
 */
public class Time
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
     * Checks if a given time is a valid point in time
     * Precondition: Year must be greater than or equal to one, day must be greater than or equal to one, month must be between 1-12, hour must be between 0-23, minute must be between 0-59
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
        if (year < 1 || day < 1 || month < 1 || month > 12 || hour < 0 || hour > 23 || minute < 0 || minute > 59)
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
     * @param other as a Time
     * @return A integer signfying the difference between the two times.
     */
    public int compareTo(Time other)
    {
        // Compare year first then move down the list to minute if all other are equal
        if (year != other.year) return year - other.year;
        else if (month != other.month) return month - other.month;
        else if (day != other.day) return day - other.day;
        else if (hour != other.hour) return hour - other.hour;
        else return minute - other.minute;
    }

    /** 
     * Compares two time objects to see if they are equal
     * Precondition: otherObject can not be null
     * @param otherObject as an Object
     * @return A boolean value signifying if the two times are equal
     */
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
     * Converts a time to a formatted string
     * @return A String containing the formatted time
     */
    public String toString()
    {
        return String.format("%04d/%02d/%02d, %02d:%02d", year, month, day, hour, minute);
    }
}