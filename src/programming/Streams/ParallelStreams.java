package programming.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ParallelStreams {
    public static void main(String[] args) {
       String[] countries = {"USA", "Canada", "Mexico", "Brazil", "Argentina", "Chile", "Peru", "Colombia", "Ecuador", "Venezuela"};
       List<String> countriesList = Arrays.asList(countries);

       // Parallel stream is a stream that processes the elements in parallel
       // The stream is divided into multiple sub-streams, and each sub-stream is processed in parallel
       // The sub-streams are then combined into a single stream by a single thread
       List<String> processCountries = countriesList
       .parallelStream()
       .map(country -> {
            System.out.println("Uppercasing " + country + " on " + Thread.currentThread().getName());
            return country.toUpperCase();
        })
        .map(country -> {
            System.out.println("Adding exclamation mark to " + country + " on " + Thread.currentThread().getName());
            return country + "!";
        })
        .collect(Collectors.toList());
        System.out.println("processCountries = " + processCountries);
    }
}
