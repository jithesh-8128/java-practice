import java.io.*;
import java.util.*;

public class milkpails {
public static void main(String[] args) throws IOException {
     Scanner scanner = new Scanner(new File("pails.in"));
        PrintWriter out = new PrintWriter("pails.out");
       // Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int m = scanner.nextInt();
        int chinese = x*y -y -x; 
        int max  = 0;
        if(chinese<=m){
            out.println(m);

        }
        for (int i = 0; i < y; i++) {
            for (int j = 0; j < x; j++) {
            if (i*x+j*y<=m){
                max = Math.max(i*x+j*y,max);
            }
        }
        }
        out.println(max);
        out.close();
    
}
}
