package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class utils {

    private final Path file;

    public utils(Path file) {
        this.file = file;
    }

    // base reader, every other readInputs... method builds on this.
    public List<String> readInputs() throws IOException {
        return Files.readAllLines(file);
    }

    // each non-empty line as an Integer.
    public List<Integer> readInputsIntList() throws IOException {
        List<Integer> inputs = new ArrayList<>();
        // thanks craig.
        for (String line : readInputs()) {
            line = line.trim();
            if (!line.isEmpty()) {
                // add all values to the input list.
                inputs.add(Integer.parseInt(line));
            }
        }
        return inputs;
    }

    // every letter in the file in a stack with the first letter on top.
    public Deque<Character> readInputsCharStack() throws IOException {
        String all = String.join("", readInputs());

        Deque<Character> stack = new ArrayDeque<>();
        // push backwards so the first letter is pushed last and ends up on top.
        for (int i = all.length() - 1; i >= 0; i--) {
            char c = all.charAt(i);
            if (!Character.isWhitespace(c)) {
                stack.push(c);
            }
        }
        return stack;
    }
}
