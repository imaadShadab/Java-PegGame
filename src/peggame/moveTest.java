package peggame;

import org.junit.Test;
import static org.junit.Assert.*;

public class moveTest {
    @Test
    // Test to verify the getFrom method of the Move class
    public void testGetFrom() {
        // Create a Location object representing the 'from' position
        Location from = new Location(0, 0);
        // Create a Location object representing the 'to' position
        Location to = new Location(0, 0);
        // Create a Move object with the given 'from' and 'to' positions
        Move move = new Move(from, to);

        // Check if the getFrom method returns the expected 'from' position
        assertEquals(from, move.getFrom());
    }

    @Test
    // Test to verify the getTo method of the Move class
    public void testGetTo() {
        // Create a Location object representing the 'from' position
        Location from = new Location(0, 0);
        // Create a Location object representing the 'to' position
        Location to = new Location(0, 0);
        // Create a Move object with the given 'from' and 'to' positions
        Move move = new Move(from, to);

        // Check if the getTo method returns the expected 'to' position
        assertEquals(to, move.getTo());
    }
}