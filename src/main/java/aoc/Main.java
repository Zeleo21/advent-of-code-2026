package aoc;

import aoc.day01.Day01;
import aoc.day02.Day02;

public class Main {
  public static void main(String[] args) {
    int day = args.length > 0 ? Integer.parseInt(args[0]) : 1;
    switch (day) {
      case 1 -> {
        var input = Input.read(1);
        System.out.println("Day 01 - part 1: " + Day01.part1(input));
        System.out.println("Day 01 - part 2: " + Day01.part2(input));
      }
      case 2 -> {
        var input = Input.read(2);
        System.out.println("Day 02 - part 1: " + Day02.part1(input));
        System.out.println("Day 02 - part 2: " + Day02.part2(input));
      }
      default -> System.out.println("Day " + day + " not implemented yet");
    }
  }
}
