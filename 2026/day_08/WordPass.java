package day_08;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import utils.utils;

public class WordPass {

    // Java arrays don't support negative indexes, so take the last element by length
    private static String lastWord(String line) {
        String[] parts = line.trim().split(" ");
        return parts[parts.length - 1];
    }

    public static String partOne(List<String> inputList) {
        String seed = lastWord(inputList.get(0));
        int passwordStart = Integer.parseInt(lastWord(inputList.get(1)));
        int passwordLength = Integer.parseInt(lastWord(inputList.get(2)));

        System.out.println(seed);
        System.out.println(passwordStart);
        System.out.println(passwordLength);

        return "";
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_08/input.txt");
        utils helper = new utils(file);
        List<String> inputList = helper.readInputs();

        System.out.println("Part one: " + partOne(inputList));
    }
}
