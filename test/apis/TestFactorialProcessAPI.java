package apis;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestFactorialProcessAPI {

    @Test
    public void testProcessCreation() {

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        assertNotNull(process);
    }
}