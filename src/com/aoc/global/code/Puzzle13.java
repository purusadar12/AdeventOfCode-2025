package com.aoc.global.code;

import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;

public class Puzzle13 {
    public static void main(String[] args) throws IOException {

        List<String> lines = FileUtility.readFile("src/SampleInput12.txt");
//        List<String> lines = FileUtility.readFile("src/puzzle13.txt");
        String preLine = null;
        String[][] l = new String[lines.size()][lines.get(0).length()];

        int count = 0;
        for(int i=0; i<lines.size(); i++){
            String[] str = lines.get(i).trim().split("");
            l[i] = str;

            if(i==0) continue;

            for(int j=0; j<l[i].length; j++) {
                if (l[i][j].equals(".")) {
                    if (l[i - 1][j].equals("|") || l[i - 1][j].equals("S")) {
                        l[i][j] = "|";
                    }
                } else if (l[i][j].equals("^")) {
                    if (l[i - 1][j].equals("|") || l[i - 1][j].equals("S")) {
                        l[i][j-1] = "|";
                        l[i][j+1] = "|";
                        count++;
                    }
                }
            }
            System.out.println("row:" + i + "count:" +count);
        }
        for(String[] s: l){
            Arrays.stream(s).forEach(System.out::print);
            System.out.println();
        }
        System.out.println("count:" + count);
    }
}
