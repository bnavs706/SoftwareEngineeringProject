package network;

import java.math.BigInteger;
import java.util.ArrayList;

import apis.FactorialData;
import apis.FactorialDataImpl;
import apis.FileFactorialProcessImpl;
import apis.InputSource;
import apis.OutputDestination;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;

public class DataStoreServiceImpl
        extends DataStoreServiceGrpc.DataStoreServiceImplBase {

    private final FileFactorialProcessImpl process =
            new FileFactorialProcessImpl();

    @Override
    public void readData(
            ReadDataRequest request,
            StreamObserver<ReadDataResponse> responseObserver) {

        try {
            FactorialData data = process.readData(
                new InputSource(request.getLocation())
            );

            ReadDataResponse.Builder response =
                    ReadDataResponse.newBuilder();

            for (BigInteger value : data.getValues()) {
                response.addValues(value.toString());
            }

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                Status.INTERNAL
                    .withDescription(e.getMessage())
                    .asRuntimeException()
            );
        }
    }

    @Override
    public void storeData(
            StoreDataRequest request,
            StreamObserver<StoreDataResponse> responseObserver) {

        try {
            ArrayList<BigInteger> values = new ArrayList<>();

            for (String value : request.getValuesList()) {
                values.add(new BigInteger(value));
            }

            process.dataStore(
                new OutputDestination(request.getLocation()),
                new FactorialDataImpl(values)
            );

            responseObserver.onNext(
                StoreDataResponse.newBuilder()
                    .setSuccess(true)
                    .build()
            );

            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                Status.INTERNAL
                    .withDescription(e.getMessage())
                    .asRuntimeException()
            );
        }
    }
}