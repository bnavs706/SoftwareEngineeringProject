package network;

import apis.FactorialConceptualImpl;
import apis.MultiThreadedFactorialNetworkImpl;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public class ComputeServer {

    public static void main(String[] args) throws Exception {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50052)
                .usePlaintext()
                .build();

        FactorialConceptualImpl conceptual =
                new FactorialConceptualImpl();

        RemoteFactorialProcessImpl process =
                new RemoteFactorialProcessImpl(channel);

        MultiThreadedFactorialNetworkImpl coordinator =
                new MultiThreadedFactorialNetworkImpl(
                    conceptual, process
                );

        Server server = ServerBuilder.forPort(50051)
                .addService(new ComputeServiceImpl(coordinator))
                .build()
                .start();

        Runtime.getRuntime().addShutdownHook(
            new Thread(() -> {
                server.shutdown();
                channel.shutdownNow();
            })
        );

        System.out.println("Compute server started on port 50051");

        server.awaitTermination();
    }
}