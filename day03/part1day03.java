import java.io.*;

public class part1day03{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("day03/input.txt"));

        StringBuilder[] lines = new StringBuilder[1000];
        int r = 0;

        String line;
        while ((line = br.readLine()) != null){
            lines[r] = new StringBuilder(line);
            r++;
        }

        br.close();

        int c = lines[0].length();
        int result = 0;

        /*
        loop through every position in grid.
        if current position has a tree, then look for the next tree in the same row
        for each pair of trees in the same row, find the distance between them and 
        check if there is also a pair of trees in the row that is the distance d
        away from the current row. if so, then we have a square, and then we add to result !!
        */
        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                if (lines[i].charAt(j) == '#'){
                    for(int j2 = j + 1; j2 < c; j2++){
                        if (lines[i].charAt(j2) == '#'){
                            int dist = j2 - j; // distance btwn 2 # 
                            int bottom = i+dist;

                            if (bottom < r){
                                if (lines[bottom].charAt(j) == '#' && lines[bottom].charAt(j2) == '#'){
                                    result++;
                                }
                            }

                        }
                    }
                }
            }

        }

        System.out.println(result);


    }
}