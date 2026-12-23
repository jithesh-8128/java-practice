import java.io.*;
import java.util.*;

public class diamondcollector {
public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File("diamond.in"));
        PrintWriter out = new PrintWriter("diamond.out");
        //Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] diamonds = new int[n];
        int max = 0; 
        int c = 0;
        int c2 = 0;
        for (int index = 0; index < n; index++) {
            diamonds[index]= scanner.nextInt();
        }
        for(int i = 0;i<n;i++){
            c2=0;
            c=0;
            for (int j = 0; j < diamonds.length; j++) {
                if(diamonds[i]-diamonds[j]<=k&&diamonds[i]-diamonds[j]>=0){
                    c++;
                }
                if(diamonds[i]-diamonds[j]>=k-2*k && diamonds[i]-diamonds[j]<=0){
                    c2++;
                }

            }
            
           
            max = Math.max(max,Math.max(c,c2));
        }
        out.println(max);
        out.close();

}
}
