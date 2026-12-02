import java.io.*;

public class part2{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("day02/input.txt"));
        String input = br.readLine().trim();
        br.close();

        String order = "roygbv";
        int pos = 0;
        int dist = 0;

        for (int i = 0; i < input.length(); i++){
            char c = input.charAt(i);
            int target = order.indexOf(c);
            int numSteps = (target-pos+6) % 6;

            if (numSteps == 0){ // same color so 1 more cycle i think?
                numSteps = 6;
            }

            dist += numSteps;
            pos = target;

        }

        System.out.println(dist);
    }
}