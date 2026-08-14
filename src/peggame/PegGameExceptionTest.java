package peggame;

import org.junit.Assert;
import org.junit.Test;

public class PegGameExceptionTest {
    @Test
    // Test to verify the constructor and getMessage method of the PegGameException class
    public void testPegGameException() {
        // Define the message to be used in the exception
        String message = "Test Run";

        try {
            // Throw a PegGameException with the defined message
            throw new PegGameException(message);
        } catch (PegGameException e) {
            // Check if the message retrieved from the exception matches the expected message
            Assert.assertEquals(message, e.getMessage());
        }
    }
}
