import java.io.*;

public class part2day03{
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

        /* for two points, the vector between them is (x2-x1, y2-y1) in generalto find the other two corners we can rotate that vector by pi/2. we get: (y1-y2, x2-x1) and (y2-y1, x1-x2)
        so the other two points are (x1 + y1 - y2, y1 + x2 - x1) and (x2 + y2 - y1, y2 + x1 - x2) */

        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                if (lines[i].charAt(j) == '#'){
                    for (int i2 = i; i2 < r; i2++){
                        for (int j2 = (i2 == i ? j+1 : 0); j2 < c; j2++){
                            if (lines[i2].charAt(j2) == '#'){
                                int dx = j2-j;
                                int dy = i2-i;

                                int x3 = j2-dy;
                                int y3 = i2+dx;
                                int x4 = j-dy;
                                int y4 = i+dx;

                                if (x3 >= 0 && x3 < c && y3 >= 0 && y3 < r && x4 >= 0 && x4 < c &&  y4 >= 0 && y4 < r && 
                                    lines[y3].charAt(x3) == '#' && lines[y4].charAt(x4) == '#'){
                                    result++;
                                }

                                x3 = j2+dy;
                                y3 = i2-dx;
                                x4 = j+dy;
                                y4 = i-dx;

                                if (x3 >= 0 && x3 < c &&  y3 >= 0 && y3 < r && x4 >= 0 && x4 < c &&  y4 >= 0 && y4 < r && 
                                    lines[y3].charAt(x3) == '#' && lines[y4].charAt(x4) == '#'){
                                    result++;
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.println(result/4);
    }
}