package network;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class DataStoreServer {

    public static void main(String[] args) throws Exception {

        Server server = ServerBuilder.forPort(50052)
                .addService(new DataStoreServiceImpl())
                .build()
                .start();

        Runtime.getRuntime().addShutdownHook(
            new Thread(() -> server.shutdown())
        );

        System.out.println("Data store server started on port 50052");

        server.awaitTermination();
    }
}