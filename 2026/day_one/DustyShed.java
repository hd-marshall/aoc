package day_one;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class DustyShed {

    static List<Integer> readInputs(Path file) throws IOException {
        List<Integer> inputs = new ArrayList<>();
        // thanks craig.
        for (String line : Files.readAllLines(file)) {
            line = line.trim();
            if (!line.isEmpty()) {
                // add all values to the input list.
                inputs.add(Integer.parseInt(line));
            }
        }
        return inputs;
    }

    public static void main(String[] args) throws IOException {
        // get the input values for the problem.
        Path file = Path.of("2026/day_one/partOneInput.txt");
        List<Integer> idList = readInputs(file);

        // make the dict for tallying up sum of the ids.
        HashMap<Integer, Integer> idMap = new HashMap<>();

        for (Integer id : idList) {
            // idMap.merge(id, 1, Integer::sum);

            // key not in dict, add it with a value.
            if (!idMap.containsKey(id)) {
                idMap.put(id, 1);
            }

            int value = idMap.get(id);
            // key in dict, add a increment the value.
            idMap.put(id, value + 1);
        }

        // 1 * idMap[maxValue] = the initial times will work.
        Integer highestTotalProduct = 1;
        Integer lowestTotalProduct = 1;

        // sort the input numbers by how often they appear.
        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(idMap.entrySet());
        entries.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed());

        // PART ONE ANSWER.
        for (int i = 0; i < 3; i++) {
            Map.Entry<Integer, Integer> entry = entries.get(i);
            highestTotalProduct *= entry.getKey();
        }
        System.out.println(highestTotalProduct);

        // PART TWO ANSWER.
        int stop = Math.max(0, entries.size() - 3);
        for (int i = entries.size() - 1; i >= stop; i--) {
            Map.Entry<Integer, Integer> entry = entries.get(i);
            lowestTotalProduct *= entry.getKey();
        }
        System.out.println(lowestTotalProduct);
    }
}
