package dayplanner;

/**
 * Represents an exception that is thrown when a time is created that is invalid.
 * @author Jamie Boseley
 * @since 2026-11-28
 * @version 1.0 
 */
public class InvalidTimeException extends Exception
{
    /**
     * Constructs an invalid time exception with a provided message.
     * @param message as a String
     */
    public InvalidTimeException(String message)
    {
        super(message);
    }
}