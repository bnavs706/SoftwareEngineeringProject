package apis;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.PrintWriter;

public class FileFactorialProcessImpl implements FactorialProcessAPI {

    @Override
    public FactorialData readData(InputSource inputSource) {

        if (inputSource == null) {
            throw new IllegalArgumentException(
                "Input source cannot be null"
            );
        }

        String filename = inputSource.getLocation();

        if (filename == null || filename.isBlank()) {
            throw new IllegalArgumentException(
                "Input filename cannot be empty"
            );
        }

        ArrayList<BigInteger> numbers = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(filename))) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                BigInteger number = new BigInteger(line.trim());

                numbers.add(number);
            }

            if (scanner.ioException() != null) {
                throw new IllegalStateException(
                    "Cannot read input file: " + filename,
                    scanner.ioException()
                );
            }

        } catch (FileNotFoundException e) {

            throw new IllegalArgumentException(
                "Cannot find input file: " + filename, e
            );
        }

        return new FactorialDataImpl(numbers);
    }

    @Override
    public void dataStore(OutputDestination outputDestination,
                          FactorialData results) {

        if (outputDestination == null) {
            throw new IllegalArgumentException(
                "Output destination cannot be null"
            );
        }

        String filename = outputDestination.getLocation();

        if (filename == null || filename.isBlank()) {
            throw new IllegalArgumentException(
                "Output filename cannot be empty"
            );
        }

        if (results == null || results.getValues() == null) {
            throw new IllegalArgumentException(
                "Results cannot be null"
            );
        }

        ArrayList<BigInteger> values = new ArrayList<>();

        for (BigInteger number : results.getValues()) {

            if (number == null) {
                throw new IllegalArgumentException(
                    "Result number cannot be null"
                );
            }

            values.add(number);
        }

        try (PrintWriter writer = new PrintWriter(new File(filename))) {

            boolean first = true;

            for (BigInteger number : values) {

                if (!first) {
                    writer.print(",");
                }

                writer.print(number);
                first = false;
            }

            writer.println();

            if (writer.checkError()) {
                throw new IllegalStateException(
                    "Cannot write output file: " + filename
                );
            }

        } catch (FileNotFoundException e) {

            throw new IllegalArgumentException(
                "Cannot write output file: " + filename, e
            );
        }
    }
}