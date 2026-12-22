import java.util.Scanner;
import java.io.*;
public class bucketlist {
public static void main(String[] args)throws IOException {
        Scanner scanner = new Scanner(new File("blist.in"));
        PrintWriter out = new PrintWriter("blist.out");
        //Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int max = 0;  
        int[] y = new int[3*x];
        for(int i = 0 ; i<3*x;i++){
            y[i]= scanner.nextInt();
            if((i+1)%3 == 0){
                max+=y[i];
            }
        }
        for(int i = 1; i<3*x; i+=3){
            for(int j = 0; j<3*x;j+=3){
                if(y[i]<=y[j]){
                    max =max -Math.min(y[i+1],y[j+2]);
                    j=3*x;
                }
            }
        }
        out.println(max);
        out.close();
        

}
}
