package dayplanner;

/**
 * Represents an exception that is thrown when an activity is created with invalid parameters.
 * @author Jamie Boseley
 * @since 2026-11-29
 * @version 1.0 
 */
public class InvalidActivityException extends Exception
{
    /**
     * Constructs an invalid activity exception with a provided message.
     * @param message as a String
     */
    public InvalidActivityException(String message)
    {
        super(message);
    }
}