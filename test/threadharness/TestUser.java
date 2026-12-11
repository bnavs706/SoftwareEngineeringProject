package threadharness;

import java.io.File;

import apis.FactorialNetworkAPI;
import apis.FactorialRequest;
import apis.FactorialResponse;

public class TestUser {

    private final FactorialNetworkAPI coordinator;

    public TestUser(FactorialNetworkAPI coordinator) {
        this.coordinator = coordinator;
    }

    public void run(String outputPath) {

        String inputPath =
                "test" + File.separatorChar + "testInputFile.test";

        FactorialRequest request = new FactorialRequest(
                inputPath,
                outputPath,
                null,
                ";",
                true
        );

        FactorialResponse response =
                coordinator.factorialRequest(request);

        if (!"Computation successful".equals(response.getMessage())) {
            throw new IllegalStateException(response.getMessage());
        }
    }
}