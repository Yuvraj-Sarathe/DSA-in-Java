//TODO: Find the most frequently sighted bird type; ties resolve to the smallest id - HackerRank migratoryBirds
// Time: O(n) - one frequency pass + one pass over at most 5 types
// Space: O(1) - HashMap bounded by 5 bird types

/*
! HackerRank: an array of bird sightings, each entry a type id between 1 and 5. Return the id of the most frequently sighted type; if several types tie on sightings, return the SMALLEST such id.
*/

/*
! Example: sightings [1, 4, 4, 4, 5, 3] → type 4 (three times).
*/

//! Count frequencies with a HashMap (bounded by 5 keys, so O(n) single pass).
//! Then one pass over the map entries picking the highest count, breaking ties by the smaller key — count > max, or count == max && value < current.
//! O(n) time, O(1) space (≤5 entries). stdin-driven main — run the file itself.

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'migratoryBirds' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static int migratoryBirds(List<Integer> arr) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        int maxValue = Integer.MAX_VALUE;
        int maxCount = 0;
        
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();
            
            if (count > maxCount || (count == maxCount && value < maxValue)) {
                maxCount = count;
                maxValue = value;
            }
        }
        
        return maxValue;

    }

}

public class Migration_of_Birds {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int result = Result.migratoryBirds(arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
