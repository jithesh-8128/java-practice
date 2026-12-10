import java.util.Scanner;
import java.io.*;

public class cowsignal {
    public static void main(String[] args) throws IOException {
    Scanner scanner = new Scanner(new File("cowsignal.in"));
    PrintWriter out = new PrintWriter("cowsignal.out");
    String h = "";
    char place = 'a';
    String p = "";
    int m = scanner.nextInt();
    int n = scanner.nextInt();
    int k = scanner.nextInt();
    String x[] = new String[m];
        for(int i = 0;i<m;i++){
            x[i]= scanner.next();
        }
        for(int i = 0; i < m; i++){
            for(int j = 0;j< n; j++){
                place = x[i].charAt(j);
                p = String.valueOf(place);
                out.print(p.repeat(k));
                h = h + p.repeat(k);
            }
            out.println(("\n"+h).repeat(k-1));
            h = "";
            
        }
        out.close();
    }
}
