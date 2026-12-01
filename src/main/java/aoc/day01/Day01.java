package aoc.day01;

import java.util.HashMap;
import java.util.List;

public final class Day01 {

  private static HashMap<Integer, Integer> getMappedInput(List<String> input) {
    HashMap<Integer, Integer> mappedInput = new HashMap<>();

    for (String line : input) {
      int currentLine = Integer.parseInt(line);
      Integer currentStoredValue = mappedInput.get(currentLine);

      if (currentStoredValue == null) {
        mappedInput.put(currentLine, 1);
      } else {
        mappedInput.put(currentLine, currentStoredValue + 1);
      }
    }

    return mappedInput;
  }

  private static int[] getThreeMostPresentItems(HashMap<Integer, Integer> map) {
    return map.entrySet().stream()
        .sorted(HashMap.Entry.<Integer, Integer>comparingByValue().reversed())
        .limit(3)
        .mapToInt(HashMap.Entry::getKey)
        .toArray();
  }

  private static int[] getThreeLeastPresentItems(HashMap<Integer, Integer> map) {
    return map.entrySet().stream()
        .sorted(HashMap.Entry.<Integer, Integer>comparingByValue())
        .limit(3)
        .mapToInt(HashMap.Entry::getKey)
        .toArray();
  }

  public static int part1(List<String> input) {
    HashMap<Integer, Integer> mappedInput = getMappedInput(input);
    int[] results = getThreeMostPresentItems(mappedInput);
    return results[0] * results[1] * results[2];
  }

  public static int part2(List<String> input) {
    HashMap<Integer, Integer> mappedInput = getMappedInput(input);
    int[] results = getThreeLeastPresentItems(mappedInput);
    return results[0] * results[1] * results[2];
  }
}
