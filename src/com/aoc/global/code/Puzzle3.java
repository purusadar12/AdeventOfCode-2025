package com.aoc.global.code;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Puzzle3 {
    public static void main(String[] args) throws IOException {
//       List<String> lines=  FileUtility.readFile("src/SampleInput_puzzle2.txt");
        List<String> lines=  FileUtility.readFile("src/puzzle-3.txt");

       for(String line : lines){
           String[] range = line.split(",");
           List<Long> list = new ArrayList<>();
           for(String r : range){
               String[] endVals = r.split("-");
               System.out.println("range:" + r);
               if(endVals[0].length() == endVals[1].length() && endVals[0].length() %2 == 1){
                   System.out.println("skippping range:" + r);
               }else{


                   long start = Long.parseLong(endVals[0]);
                   long end = Long.parseLong(endVals[1]);
                   long curr = start;

                     while(curr <= end && curr >=start){
                         int l = String.valueOf(curr).length();
                         if(l%2 ==1){
                             curr = (curr/10) *10 +10;
//                             System.out.println("next curr:" + curr);
                             continue;
                         }

                         String halfString = String.valueOf(curr).substring(0, l/2);
                         long seq = Long.parseLong(halfString + halfString);
                         if(seq > end){
                             break;
                         }else if(seq <=end && seq >= start) {
                             System.out.println("adding seq:" + seq);
                             list.add(seq);
                         }
                             curr = Long.parseLong(String.valueOf(Long.parseLong(halfString) +1) + String.valueOf(Long.parseLong(halfString) +1) );
                     }

                     System.out.println("Range:" + r + " valid count:" + list );
               }
           }

           long total = 0;
           for(long i : list){
               total = total +i ;
           }

           System.out.println(" valid count:" + list + " total:" + total);

       }
    }
}
