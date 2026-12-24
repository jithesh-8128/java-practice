import java.io.*;
import java.util.*;
public class cowgym {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File("gymnastics.in"));
        PrintWriter out = new PrintWriter("gymnastics.out");
        //Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int n = scanner.nextInt();
        int c1 = 0;
        int c2 = 0;
        int max = 0;
        boolean greater = true;
        int[] x = new int[k*n];
        for (int index = 0; index < k*n; index++) {
            x[index] = scanner.nextInt();
        }
        for(int i = 1; i<n+1; i++){
            for(int j = 1; j<n+1;j++){
                if(i!=j){
                    greater = true;
                    for(int l = 0; l<k*n;l++){
                        if(x[l]==i){
                            c1++;
                        }else if(x[l]==j){
                            c2++;
                        }
                        if(c1>c2){
                            greater = false;
                        }
                    }
                    if(greater){
                        max++;
                    }
                }
            }
         }   
out.println(max);
out.close();
}}
