import java.io.File;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(new File("2025-Day1/input_file.txt"));
        
        int dial = 50;
        int zeros = 0;

        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;

            char dir = line.charAt(0);
            int steps = Integer.parseInt(line.substring(1));

            if (dir == 'R') {
                dial = (dial + steps) % 100;
            } else {
                dial = (dial - steps) % 100;
                if (dial < 0) dial += 100;
            }

            if (dial == 0) {
                zeros++;
            }
        }

        System.out.println(zeros);
        in.close();
    }
}
