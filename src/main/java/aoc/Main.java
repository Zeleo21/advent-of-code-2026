package aoc;

import aoc.day01.Day01;

public class Main {
    public static void main(String[] args) {
        int day = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        switch (day) {
            case 1 -> {
                var input = Input.read(1);
                System.out.println("Day 01 - part 1: " + Day01.part1(input));
                System.out.println("Day 01 - part 2: " + Day01.part2(input));
            }
            default -> System.out.println("Day " + day + " not implemented yet");
        }
    }
}
