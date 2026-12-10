package apis;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestFactorialProcessAPI {

    @Test
    public void testProcessCreation() {

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        assertNotNull(process);
    }

    @Test
    public void testNullInputSource() {

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        assertThrows(IllegalArgumentException.class, () -> {
            process.readData(null);
        });
    }

    @Test
    public void testEmptyFilename() {

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        assertThrows(IllegalArgumentException.class, () -> {
            process.readData(new InputSource(""));
        });
    }

    @Test
    public void testNullResults() {

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        assertThrows(IllegalArgumentException.class, () -> {
            process.dataStore(
                new OutputDestination("output.txt"), null
            );
        });
    }
}