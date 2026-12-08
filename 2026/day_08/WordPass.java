package day_08;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import utils.utils;

public class WordPass {

    // so take the last element by length.
    private static String lastWord(String line) {
        String[] parts = line.trim().split(" ");
        return parts[parts.length - 1];
    }

    private static String partOne(List<String> inputList) {
        String seed = lastWord(inputList.get(0));
        int passwordStart = Integer.parseInt(lastWord(inputList.get(1)));
        int passwordLength = Integer.parseInt(lastWord(inputList.get(2)));

        String generatedSeed = seed;

        // step 1 is done here, so the loop starts at step 2.
        int n = 2;
        generatedSeed += seed.charAt(0);

        while (n >= 0) {

            // the password ends at index passwordStart - 1 + passwordLength.
            if (generatedSeed.length() >= passwordStart - 1 + passwordLength) {
                break;
            }

            // the N letters starting at the Nth letter are at indexes n - 1 to 2n - 2.
            String reversed = new StringBuilder(generatedSeed.substring(n - 1, n - 1 + n)).reverse().toString();
            generatedSeed += reversed;
            n++;
        } 
        
        return generatedSeed.substring(passwordStart - 1, passwordStart - 1 + passwordLength);
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_08/input.txt");
        utils helper = new utils(file);
        List<String> inputList = helper.readInputs();

        System.out.println("Part one: " + partOne(inputList));
    }
}
