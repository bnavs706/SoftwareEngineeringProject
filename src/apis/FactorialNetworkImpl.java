package apis;

import java.math.BigInteger;
import java.util.ArrayList;

public class FactorialNetworkImpl implements FactorialNetworkAPI {

    private final FactorialConceptualAPI conceptualAPI;
    private final FactorialProcessAPI processAPI;

    public FactorialNetworkImpl(
            FactorialConceptualAPI conceptualAPI,
            FactorialProcessAPI processAPI) {

        if (conceptualAPI == null || processAPI == null) {
            throw new IllegalArgumentException(
                "API dependencies cannot be null"
            );
        }

        this.conceptualAPI = conceptualAPI;
        this.processAPI = processAPI;
    }

    @Override
    public FactorialResponse factorialRequest(
            FactorialRequest request) {

        if (request == null) {
            return new FactorialResponse(
                "Error: Request cannot be null"
            );
        }

        try {
            InputSource source = request.getInputSourceObject();

            OutputDestination destination =
                request.getOutputDestinationObject();

            if (source == null || destination == null) {
                return new FactorialResponse(
                    "Error: Input and output locations are required"
                );
            }

            FactorialData data = processAPI.readData(source);

            FactorialData resultData = computeResults(data);

            processAPI.dataStore(destination, resultData);

            return new FactorialResponse("Computation successful");

        } catch (IllegalArgumentException e) {

            return new FactorialResponse(
                "Error: " + e.getMessage()
            );

        } catch (Exception e) {

            return new FactorialResponse(
                "Error: Unexpected computation failure"
            );
        }
    }

    protected BigInteger computeFactorial(BigInteger number) {

        FactorialComputationRequest request =
            new FactorialComputationRequest(number);

        return conceptualAPI.factorialOperator(request).getResult();
    }

    protected FactorialData computeResults(FactorialData data)
            throws Exception {

        ArrayList<BigInteger> results = new ArrayList<>();

        for (BigInteger number : data.getValues()) {
            results.add(computeFactorial(number));
        }

        return new FactorialDataImpl(results);
    }
}