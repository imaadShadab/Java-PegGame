package peggame;

import org.junit.Test;
import java.io.FileNotFoundException;

import static org.junit.Assert.assertEquals;

public class fileReaderTest {

    @Test
    // Test to verify parsing a valid file
    public void testParseFile_validFile() throws Exception {
        // Define the path to the valid file
        String filePath = "peggame.txt";
        // Define the expected board state after parsing the file
        String expectedBoard = " o  o  x  o  o \n o  o  x  o  o \n o  o  x  o  o \n o  o  x  o  o \n o  o  x  o  o \n";

        // Call the fileReader class to parse the file and retrieve the PegGame object
        PegGame game = fileReader.reader(filePath);

        // Get the string representation of the board after parsing
        String actualBoard = game.toString();

        // Compare the expected board state with the actual board state
        assertEquals(expectedBoard, actualBoard);
    }

    @Test(expected = FileNotFoundException.class) 
    // Test to verify handling of an invalid file
    public void testParseFile_invalidFile() throws Exception {
        // Define the path to the invalid file
        String filePath = "invalid_file.txt";

        // Attempt to parse the invalid file, which should throw a FileNotFoundException
        fileReader.reader(filePath);
    }
}
