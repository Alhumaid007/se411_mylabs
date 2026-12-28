package edu.psu.se411.lab02;

public class ParseLine implements Transformer<String, Pair<String, Integer>> {

    @Override
    public Pair<String, Integer> transform(String line) {
        String[] parts = line.split(",");
        return Pair.of(parts[0].trim(), Integer.parseInt(parts[1].trim()));
    }
}