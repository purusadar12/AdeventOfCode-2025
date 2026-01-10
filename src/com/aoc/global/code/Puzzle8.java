package com.aoc.global.code;

import java.io.IOException;
import java.util.List;

public class Puzzle8 {
    public static void main(String[] args) throws IOException {
//        List<String> lines = FileUtility.readFile("src/SampleInput_puzzle7.txt");
        List<String> lines = FileUtility.readFile("src/puzzle7.txt");

        int total = 0;
        int[][] grid = new int[lines.size()][lines.get(0).length()];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (int j = 0; j < line.length(); j++) {
                grid[i][j] = line.charAt(j) == '@' ? 1 : 0;
            }
        }
        while(true) {
            System.out.println("-----");
            int counter = 0;

            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[i].length; j++) {
                    int t = 0;

                    if (grid[i][j] == 1) {
                        for (int k = i - 1; k <= i + 1; k++) {
                            for (int l = j - 1; l <= j + 1; l++) {

                                if (k < 0 || k >= grid.length || l < 0 || l >= grid[i].length) {
                                    continue;
                                }

                                if (k == i && l == j) {
                                    continue;
                                }

                                if (grid[k][l] == 1 || grid[k][l] == 2)
                                    t++;
                            }
                        }

                        if (t < 4) {
                            grid[i][j] = 2;
                            counter++;
                        }
                    }
                    System.out.print(grid[i][j]);
                }
                System.out.println("");
            }
            System.out.println(counter);
            total += counter;
            if(counter == 0) {
                break;
            }

            for(int i = 0; i < grid.length; i++){
                for(int j = 0; j < grid[i].length; j++) {
                    if(grid[i][j] == 2){
                        grid[i][j] = 0;
                    }
                }
            }
        }
        System.out.println(total);
    }
}
