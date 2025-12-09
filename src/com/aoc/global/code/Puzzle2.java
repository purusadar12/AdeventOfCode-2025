package com.aoc.global.code;

import java.io.IOException;
import java.util.List;

import static com.aoc.global.code.FileUtility.readFile;

public class Puzzle2 {

    public static void main(String[] args) throws IOException {
        int start = 50;
        int zeros =0;
        int l=0;

        List<String> lines = readFile("src/puzzle-1.txt");
//        List<String> lines = readFile("src/Sample_Input.txt");

        for(String line : lines) {
            System.out.print("Line:" + ++l + line + "-->");
            String c = line.substring(0,1);
            int value = Integer.parseInt(line.replaceAll("[^0-9]", ""));
            int result = Direction.valueOf(c).getDirection() * value;
            System.out.print(" " +start +  "+" + result + "=");

            int preStart = start;
            int r = start + result;

            System.out.print(""+ r);
            zeros  = Math.abs(r/100) + zeros;
            if(r == 0 || r >0 && preStart<0 || r< 0 && preStart>0){
                zeros = zeros+1;
            }

            start = r%100;
            if(start <0 ){
                start = 100 +start;
            }

            System.out.println(" start=" + start + " a:" + zeros);
        }
        System.out.println("rotation through zeros =" + zeros);
}
}
