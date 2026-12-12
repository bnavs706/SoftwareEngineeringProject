package network;

import apis.FactorialConceptualImpl;
import apis.FileFactorialProcessImpl;
import apis.MultiThreadedFactorialNetworkImpl;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class ComputeServer {

    public static void main(String[] args) throws Exception {

        FactorialConceptualImpl conceptual =
                new FactorialConceptualImpl();

        FileFactorialProcessImpl process =
                new FileFactorialProcessImpl();

        MultiThreadedFactorialNetworkImpl coordinator =
                new MultiThreadedFactorialNetworkImpl(
                    conceptual, process
                );

        Server server = ServerBuilder.forPort(50051)
                .addService(new ComputeServiceImpl(coordinator))
                .build()
                .start();

        Runtime.getRuntime().addShutdownHook(
            new Thread(() -> server.shutdown())
        );

        System.out.println("Compute server started on port 50051");

        server.awaitTermination();
    }
}