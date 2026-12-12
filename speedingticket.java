import java.io.*;
import java.util.Scanner;


public class speedingticket {
    public static void main(String[] args)throws IOException{
        Scanner scanner = new Scanner(new File("speeding.in"));
        PrintWriter out = new PrintWriter("speeding.out");
       
        int pos =0;
        int m = 0;
        int c = 0;
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int[] array1 = new int[2*x];
        int[] array2 = new int[2*y];
        int[] a = new int[100];
        int[] b = new int[100];
        for(int i = 0; i < 2*x; i++){
            array1[i] = scanner.nextInt();
            if(i%2==1){
               
                for(int j = pos; j<pos+array1[i-1];j++){
                a[j]=array1[i];
                
                }
                pos  = pos + array1[i-1];
                
            }
        }
        pos = 0;
        for(int i = 0; i < 2*y; i++){
            array2[i] = scanner.nextInt();
            if(i%2==1){
            for(int j = pos; j < pos+array2[i-1];j++){
                b[j]=array2[i];
                }
                pos = pos 
                + array2[i-1];
            }
        }
        
        for(int i = 0; i<100;i++){
            c = b[i]-a[i];
            if(c>m){
                m = c;
            }
        }
            
        
        out.println(m);
        out.close();
        
        
    }
}
