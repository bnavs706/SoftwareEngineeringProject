package network;

import java.math.BigInteger;
import java.util.ArrayList;

import apis.FactorialData;
import apis.FactorialDataImpl;
import apis.FactorialProcessAPI;
import apis.InputSource;
import apis.OutputDestination;

import io.grpc.Channel;

public class RemoteFactorialProcessImpl
        implements FactorialProcessAPI {

    private final DataStoreServiceGrpc.DataStoreServiceBlockingStub stub;

    public RemoteFactorialProcessImpl(Channel channel) {
        stub = DataStoreServiceGrpc.newBlockingStub(channel);
    }

    @Override
    public FactorialData readData(InputSource inputSource) {

        ReadDataRequest request = ReadDataRequest.newBuilder()
                .setLocation(inputSource.getLocation())
                .build();

        ReadDataResponse response = stub.readData(request);

        ArrayList<BigInteger> values = new ArrayList<>();

        for (String value : response.getValuesList()) {
            values.add(new BigInteger(value));
        }

        return new FactorialDataImpl(values);
    }

    @Override
    public void dataStore(
            OutputDestination outputDestination,
            FactorialData results) {

        StoreDataRequest.Builder request =
                StoreDataRequest.newBuilder()
                    .setLocation(outputDestination.getLocation());

        for (BigInteger value : results.getValues()) {
            request.addValues(value.toString());
        }

        StoreDataResponse response =
                stub.storeData(request.build());

        if (!response.getSuccess()) {
            throw new IllegalStateException("Unable to store results");
        }
    }
}