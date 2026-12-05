import java.util.Scanner; 
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int a  = 0;
        int b = 0 ;
        Scanner scanner = new Scanner(System.in);
        int l = scanner.nextInt();
        int[] x = new int[l]; 
        a = x[0];
        for(int i = 1; i <= l; i++){
        x[i-1] = scanner.nextInt();

         if(x[i-1] >= a){
            a = x[i-1];
         }
       
        }
        scanner.close(); 
        for(int i = 0; i <= l-1; i++){
         
         if(x[i] < a && x[i] >= b){
            b = x[i];
         }
        
    }
    System.out.println(b);
    }
}