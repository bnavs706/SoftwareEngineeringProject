package network;

import java.nio.file.Files; 
import java.nio.file.Path;

import apis.FactorialNetworkAPI;
import apis.FactorialRequest;
import apis.FactorialResponse;

import io.grpc.stub.StreamObserver;

public class ComputeServiceImpl
        extends FactorialServiceGrpc.FactorialServiceImplBase {

    private final FactorialNetworkAPI coordinator;

    public ComputeServiceImpl(FactorialNetworkAPI coordinator) {
        this.coordinator = coordinator;
    }

    @Override
    public void compute(
            ComputeRequest request,
            StreamObserver<ComputeResponse> responseObserver) {

        Path temporaryInput = null;

        try {
            String inputFile = request.getInputFile();

            if (request.getNumbersCount() > 0) {
                temporaryInput = Files.createTempFile(
                    "factorial-input-", ".txt"
                );

                Files.write(
                    temporaryInput,
                    request.getNumbersList()
                );

                inputFile = temporaryInput.toString();
            }

            FactorialRequest factorialRequest =
                    new FactorialRequest(
                        inputFile,
                        request.getOutputFile(),
                        null,
                        ",",
                        true
                    );

            FactorialResponse result =
                    coordinator.factorialRequest(factorialRequest);

            ComputeResponse response =
                    ComputeResponse.newBuilder()
                        .setSuccess("Computation successful"
                            .equals(result.getMessage()))
                        .setMessage(result.getMessage())
                        .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {

            ComputeResponse response =
                    ComputeResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("Error: " + e.getMessage())
                        .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } finally {
            if (temporaryInput != null) {
                try {
                    Files.deleteIfExists(temporaryInput);
                } catch (Exception e) {
                    temporaryInput.toFile().deleteOnExit();
                }
            }
        }
    }
}