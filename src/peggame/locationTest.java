package peggame;

import org.junit.Test;
import static org.junit.Assert.*;

public class locationTest {
    @Test
    // Test to verify the getColumn method of the Location class
    public void testGetCol() {
        // Define the column value
        int col = 1;

        // Define the row value
        int row = 1;

        // Create a new Location object with the given row and column values
        Location loc = new Location(row, col);

        // Check if the getColumn method returns the expected column value
        assertEquals(col, loc.getColumn());
    }

    @Test
    // Test to verify the getRow method of the Location class
    public void testGetRow() {
        // Define the column value
        int col = 1;

        // Define the row value
        int row = 1;

        // Create a new Location object with the given row and column values
        Location loc = new Location(row, col);

        // Check if the getRow method returns the expected row value
        assertEquals(row, loc.getRow());
    }
}
