import java.io.*;

// i used a basic greedy alg for this!
public class part2{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("day02/input.txt"));
        String input = br.readLine().trim();
        br.close();

        String order = "roygbv";
        int[] count = new int[6]; // how many of each color
        for (int i = 0; i < input.length(); i++){ //fill
            count[order.indexOf(input.charAt(i))]++;
        }

        int pos = 0;
        int dist = 0;
        /*
        check how many of each color we have avail
        choose color that is furthest
         */
        for (int i = 0; i < input.length(); i++){
            for (int j = 0; j < 6; j++){
                int target = (pos-j+6) % 6;
                if (count[target] > 0){
                    int steps = 6-j;
                    dist += steps;
                    count[target]--;
                    pos = target;
                    break;
                }
            }
        }

        System.out.println(dist);
    }
}
