package apis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class MultiThreadedFactorialNetworkImpl
        extends FactorialNetworkImpl
        implements FactorialNetworkAPI {

    private static final int THREAD_COUNT = 4;

    public MultiThreadedFactorialNetworkImpl(
            FactorialConceptualAPI conceptualAPI,
            FactorialProcessAPI processAPI) {

        super(conceptualAPI, processAPI);
    }

    @Override
    protected FactorialData computeResults(FactorialData data)
            throws Exception {

        ExecutorService executor =
            Executors.newFixedThreadPool(THREAD_COUNT);

        List<Future<BigInteger>> futures = new ArrayList<>();

        ArrayList<BigInteger> results = new ArrayList<>();

        try {

            for (BigInteger number : data.getValues()) {

                futures.add(executor.submit(
                    () -> computeFactorial(number)
                ));
            }

            for (Future<BigInteger> future : futures) {
                results.add(future.get());
            }

            return new FactorialDataImpl(results);

        } catch (ExecutionException e) {

            if (e.getCause() instanceof IllegalArgumentException) {
                throw (IllegalArgumentException) e.getCause();
            }

            throw e;

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            throw e;

        } finally {

            executor.shutdownNow();
        }
    }
}