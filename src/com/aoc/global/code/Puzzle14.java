package com.aoc.global.code;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Puzzle14 {

    private class Data{
        int beamLoc;
        int side;
        int lastLine;
        public Data(int beamLoc, int side, int lastLine){
            this.beamLoc = beamLoc;
            this.side = side;
            this.lastLine = lastLine;
        }

        public int getBeamLoc() {
            return beamLoc;
        }

        public int getSide() {
            return side;
        }

        public int getLastLine() {
            return lastLine;
        }

    }

    int count =0;
    List<String> lines = null;
    public static void main(String[] args) throws IOException{
       Puzzle14 p = new Puzzle14();

       p.lines = FileUtility.readFile("src/SampleInput12.txt");
       int beamLoc = 0;
       beamLoc = p.lines.get(0).indexOf("S");
        p.backTrack(1, beamLoc,  -1, 1);
//        p.backTrack(1, beamLoc,  1);
       System.out.println("total:" + p.count);

    }

    private Data backTrack(int line, int beamLoc, int side, int lastLine) {

        if (line == lines.size()) {
            count++;
            return new Data(beamLoc, side*-1, lastLine);
        }

        if (beamLoc >= lines.get(line).length()) {
            return new Data(beamLoc, side, lastLine);
        } else if (lines.get(line).charAt(beamLoc) == '^') {
            side = -1;
            beamLoc = beamLoc + side;
            lastLine = line;

        }
        line = line + 1;
        System.out.println("line:" + line + "beam:" + beamLoc + "lastLine:" + lastLine);
        Data data = backTrack(line, beamLoc, side, lastLine);
        data = backTrack(line, beamLoc +2, side * -1, lastLine);

        return data;
//        lastLine = backTrack(lastLine, beamLoc+2, 1, lastLine);
    }
}

