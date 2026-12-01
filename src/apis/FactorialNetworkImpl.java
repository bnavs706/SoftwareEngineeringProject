package apis;

import java.math.BigInteger;
import java.util.ArrayList;

public class FactorialNetworkImpl implements FactorialNetworkAPI {

    private FactorialConceptualAPI conceptualAPI;
    private FactorialProcessAPI processAPI;

    public FactorialNetworkImpl(
            FactorialConceptualAPI conceptualAPI,
            FactorialProcessAPI processAPI) {

        this.conceptualAPI = conceptualAPI;
        this.processAPI = processAPI;
    }

    @Override
    public FactorialResponse factorialRequest(
            FactorialRequest request) {

        // Retrieve input and output locations
        InputSource source = request.getInputSourceObject();

        OutputDestination destination =
            request.getOutputDestinationObject();

        // Read numbers from the input
        FactorialData data = processAPI.readData(source);

        // Create a list to store factorial results
        ArrayList<BigInteger> results = new ArrayList<>();

        // Calculate the factorial of each number
        for (BigInteger number : data.getValues()) {

            FactorialComputationRequest computationRequest =
                new FactorialComputationRequest(number);

            FactorialComputationResult computationResult =
                conceptualAPI.factorialOperator(computationRequest);

            results.add(computationResult.getResult());
        }

        // Package the calculated results
        FactorialData resultData = new FactorialDataImpl(results);

        // Write the results
        processAPI.dataStore(destination, resultData);

        // Return a successful response
        return new FactorialResponse("Computation successful");
    }
}