package apis;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

import java.math.BigInteger;
import java.util.List;

public class TestFactorialNetworkAPI {

    @Test
    public void testFactorialRequest() {

        FactorialConceptualAPI mockConceptual =
            mock(FactorialConceptualAPI.class);

        FactorialProcessAPI mockProcess =
            mock(FactorialProcessAPI.class);

        FactorialNetworkImpl network =
            new FactorialNetworkImpl(mockConceptual, mockProcess);

        FactorialRequest request = new FactorialRequest(
            "numbers.txt",
            "results.txt",
            ":",
            "\n",
            true
        );

        // Simulate reading the number 5
        FactorialData inputData = new FactorialDataImpl(
            List.of(BigInteger.valueOf(5))
        );

        when(mockProcess.readData(any(InputSource.class)))
            .thenReturn(inputData);

        // Simulate calculating 5! = 120
        when(mockConceptual.factorialOperator(
            any(FactorialComputationRequest.class)))
            .thenReturn(new FactorialComputationResult(
                BigInteger.valueOf(120)
            ));

        assertNotNull(network);

        assertEquals("numbers.txt", request.getInputSource());
        assertEquals("results.txt", request.getOutputDestination());

        FactorialResponse response =
            network.factorialRequest(request);

        assertNotNull(response);
        assertEquals("Computation successful", response.getMessage());

        // Verify that the APIs were called
        verify(mockProcess).readData(any(InputSource.class));

        verify(mockConceptual).factorialOperator(
            any(FactorialComputationRequest.class));

        verify(mockProcess).dataStore(
            any(OutputDestination.class),
            any(FactorialData.class));
    }
}