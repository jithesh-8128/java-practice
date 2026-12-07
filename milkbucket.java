import java.io.*;
import java.util.Scanner;
public class milkbucket {
 public static void main(String[] args) throws IOException {
    Scanner scanner = new Scanner(new File("mixmilk.in"));
    PrintWriter out = new PrintWriter("mixmilk.out");
    int[] x = new int[3];
    int a = scanner.nextInt();
    x[0]=scanner.nextInt();
    int b = scanner.nextInt();
    x[1]=scanner.nextInt();
    int c = scanner.nextInt();
    x[2]=scanner.nextInt();
    
    
    
    for(int i = 0; i<= 99 ; i++){
      if(i%3==2){
      if(a-x[0]>=x[2]){
        x[0]=x[2]+x[0];
        x[2]=0;
      }
      else{
        x[2] = x[2]-(a-x[0]);
        x[0] = a;
        
      }
      }
      if(i%3==1){
      if(c-x[2]>=x[1]){
        x[2]=x[1]+x[2];
        x[1]=0;
      }
      else{
        x[1] = x[1]-(c-x[2]);
        x[2] = c;
        
      }
      }
      if(i%3==0){
      if(b-x[1]>=x[0]){
        x[1]=x[0]+x[1];
        x[0]=0;
      }else{
        x[0] = x[0]-(b-x[1]);
        x[1] = b;
        
      }
      }
      
      
    }
    out.println(x[0]);
    out.println(x[1]);
    out.println(x[2]);
    out.close();

 }
}
