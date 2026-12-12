package network;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class FactorialClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        try (Scanner scanner = new Scanner(System.in)) {

            FactorialServiceGrpc.FactorialServiceBlockingStub stub =
                    FactorialServiceGrpc.newBlockingStub(channel);

            ComputeRequest.Builder request =
                    ComputeRequest.newBuilder();

            System.out.println("Factorial Compute Engine");
            System.out.println("1. Enter numbers manually");
            System.out.println("2. Upload an input file");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            if ("1".equals(choice)) {

                System.out.print("Enter numbers separated by commas: ");

                String input = scanner.nextLine();

                for (String number : input.split(",")) {
                    request.addNumbers(number.trim());
                }

            } else if ("2".equals(choice)) {

                System.out.print("Enter input file path: ");

                String inputFile = scanner.nextLine();

                for (String line : Files.readAllLines(Path.of(inputFile))) {
                    request.addNumbers(line.trim());
                }

            } else {

                System.out.println("Invalid option.");
                return;
            }

            System.out.print("Enter output filename: ");

            String outputFile = scanner.nextLine();

            request.setOutputFile(outputFile);

            System.out.println("Sending request to compute server...");

            ComputeResponse response = stub.compute(request.build());

            if (response.getSuccess()) {

                System.out.println("Computation successful!");
                System.out.println("Output saved to: " + outputFile);

            } else {

                System.out.println("Computation failed.");
                System.out.println(response.getMessage());
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            channel.shutdownNow();
        }
    }
}