package aoc.day02;

import java.util.HashMap;
import java.util.List;

public final class Day02 {

  private static String waypoints = "roygbv";

  private static int getNextDistanceFromCurrentWaypoint(char currentWaypoint, char instruction) {
    if (currentWaypoint == instruction) {
      return waypoints.length();
    }
    int distance = 0;
    char waypoint = currentWaypoint;
    while (waypoint != instruction) {
      distance++;
      int nextIndex = (waypoints.indexOf(waypoint) + 1) % waypoints.length();
      waypoint = waypoints.charAt(nextIndex);
    }
    return distance;
  }

  public static int part1(List<String> input) {
    int totalDistance = 0;
    char currentWaypoint = 'r';
    for (String line : input) {
      for (int i = 0; i < line.length(); i++) {
        char currentInstruction = line.charAt(i);
        totalDistance += getNextDistanceFromCurrentWaypoint(currentWaypoint, currentInstruction);
        currentWaypoint = currentInstruction;
      }
    }
    return totalDistance;
  }

  private static HashMap<Character, Integer> getMappedInput(List<String> input) {
    HashMap<Character, Integer> mappedInput = new HashMap<>();

    for (String line : input) {
      for (int i = 0; i < line.length(); i++) {
        char currentChar = line.charAt(i);
        mappedInput.merge(currentChar, 1, Integer::sum);
      }
    }

    return mappedInput;
  }

  public static int part2(List<String> input) {
    HashMap<Character, Integer> counts = getMappedInput(input);
    int remaining = counts.values().stream().mapToInt(Integer::intValue).sum();

    int n = waypoints.length();
    int pos = waypoints.indexOf('r');
    int totalDistance = 0;

    while (remaining > 0) {
      for (int k = 0; k < n; k++) {
        int candidateIndex = (pos - k + n) % n;
        char candidate = waypoints.charAt(candidateIndex);
        int left = counts.getOrDefault(candidate, 0);

        if (left > 0) {
          totalDistance += n - k;
          counts.put(candidate, left - 1);
          pos = candidateIndex;
          remaining--;
          break;
        }
      }
    }

    return totalDistance;
  }
}
