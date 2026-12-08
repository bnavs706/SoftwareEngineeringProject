package apis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;

public class FactorialConceptualImplTest {

    @Test
    public void testFactorialOfFour() {

        FactorialConceptualImpl conceptual =
            new FactorialConceptualImpl();

        FactorialComputationRequest request =
            new FactorialComputationRequest(
                BigInteger.valueOf(4)
            );

        FactorialComputationResult result =
            conceptual.factorialOperator(request);

        assertEquals(
            BigInteger.valueOf(24),
            result.getResult()
        );
    }

    @Test
    public void testNegativeFactorial() {

        FactorialConceptualImpl conceptual =
            new FactorialConceptualImpl();

        FactorialComputationRequest request =
            new FactorialComputationRequest(
                BigInteger.valueOf(-5)
            );

        assertThrows(IllegalArgumentException.class, () -> {
            conceptual.factorialOperator(request);
        });
    }

    @Test
    public void testNullRequest() {

        FactorialConceptualImpl conceptual =
            new FactorialConceptualImpl();

        assertThrows(IllegalArgumentException.class, () -> {
            conceptual.factorialOperator(null);
        });
    }

    @Test
    public void testNullInput() {

        FactorialConceptualImpl conceptual =
            new FactorialConceptualImpl();

        FactorialComputationRequest request =
            new FactorialComputationRequest(null);

        assertThrows(IllegalArgumentException.class, () -> {
            conceptual.factorialOperator(request);
        });
    }
}