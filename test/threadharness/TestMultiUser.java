package threadharness;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import apis.MultiThreadedFactorialNetworkImpl;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import apis.FactorialNetworkAPI;
import apis.FactorialNetworkImpl;
import apis.FactorialConceptualImpl;
import apis.FileFactorialProcessImpl;

public class TestMultiUser {

    private FactorialNetworkAPI coordinator;

    @BeforeEach
    public void initializeComputeEngine() {

        coordinator = new FactorialNetworkImpl(
                new FactorialConceptualImpl(),
                new FileFactorialProcessImpl()
        );
    }

    @Test
    public void compareMultiAndSingleThreaded() throws Exception {

        int threadCount = 4;

        List<TestUser> testUsers = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            testUsers.add(new TestUser(coordinator));
        }

        // Run single threaded
        String singleThreadFilePrefix =
                "testMultiUser.singleThreadOut.tmp";

        for (int i = 0; i < threadCount; i++) {

            File singleThreadedOut =
                    new File(singleThreadFilePrefix + i);

            singleThreadedOut.deleteOnExit();

            testUsers.get(i).run(
                    singleThreadedOut.getCanonicalPath()
            );
        }

        // Run multi threaded
        FactorialNetworkAPI parallelCoordinator =
                new MultiThreadedFactorialNetworkImpl(
                    new FactorialConceptualImpl(),
                    new FileFactorialProcessImpl()
                );
        
        ExecutorService threadPool =
                Executors.newCachedThreadPool();

        List<Future<?>> results = new ArrayList<>();

        String multiThreadFilePrefix =
                "testMultiUser.multiThreadOut.tmp";

        try {
            for (int i = 0; i < threadCount; i++) {

                File multiThreadedOut =
                        new File(multiThreadFilePrefix + i);

                multiThreadedOut.deleteOnExit();

                String multiThreadOutputPath =
                        multiThreadedOut.getCanonicalPath();

                TestUser testUser = new TestUser(parallelCoordinator);

                results.add(threadPool.submit(
                    () -> testUser.run(multiThreadOutputPath)
                ));
            }

            for (Future<?> future : results) {
                future.get();
            }

        } finally {
            threadPool.shutdown();
        }

        // Compare the outputs
        List<String> singleThreaded =
                loadAllOutput(singleThreadFilePrefix, threadCount);

        List<String> multiThreaded =
                loadAllOutput(multiThreadFilePrefix, threadCount);

        Assertions.assertEquals(singleThreaded, multiThreaded);
    }

    private List<String> loadAllOutput(
            String prefix, int threadCount) throws IOException {

        List<String> result = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {

            File output = new File(prefix + i);

            result.addAll(
                    Files.readAllLines(output.toPath())
            );
        }

        return result;
    }
}
