import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1Part2 {
    public static void main(String[] args) {
        long answer = 1;
        ArrayList<String> lines = getFileData("2026Day1/input_file.txt");

        int[] counts = new int[1000];

        for (String line : lines) {
            int num = Integer.parseInt(line.trim());
            counts[num]++;
        }

        for (int round = 0; round < 3; round++) {
            int lowCount = 1000;
            int bestLowNum = 0;

            for (int i = 0; i < counts.length; i++) {
                if (counts[i] > 0 && counts[i] < lowCount) {
                    lowCount = counts[i];
                    bestLowNum = i;
                }
            }

            answer = answer * bestLowNum;
            counts[bestLowNum] = 0; 
        }

        System.out.println(answer);
    }

    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            s.close();
            return fileData;
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return fileData;
        }
    }
}
