package project.checkpointests;

import apis.FactorialConceptualAPI;
import apis.FactorialConceptualImpl;
import apis.FactorialProcessAPI;
import apis.FileFactorialProcessImpl;
import apis.FactorialNetworkAPI;
import apis.FactorialNetworkImpl;
import apis.FactorialRequest;

public class ManualTestingFramework {
    
    public static final String INPUT = "manualTestInput.txt";
    public static final String OUTPUT = "manualTestOutput.txt";

    public static void main(String[] args) {

        FactorialConceptualAPI conceptual =
            new FactorialConceptualImpl();

        FactorialProcessAPI process =
            new FileFactorialProcessImpl();

        FactorialNetworkAPI network =
            new FactorialNetworkImpl(conceptual, process);

        // TODO 2: Run the computation

        FactorialRequest request = new FactorialRequest(
            INPUT,
            OUTPUT,
            null,
            ",",
            true
        );

        network.factorialRequest(request);
    }
}
