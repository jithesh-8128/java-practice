import java.io.*;
import java.util.Scanner;

public class lostcow {
    public static void main(String[] args)throws IOException{
        Scanner scanner = new Scanner(new File("lostcow.in"));
        PrintWriter out = new PrintWriter("lostcow.out");
        
        int org = scanner.nextInt();
        int cow = scanner.nextInt();
        scanner.close();
        
        int counter = 0;
        int m = org;
        int tracker = org;
        double p = 0;
        
            
        
        for(int i = 0; i<=11;i++){
            if(m==cow){
                break;
            }
            p = Math.pow(2,i);
            if (i%2==0){
            tracker = org + (int)p;  
            
            }else{
                tracker = org - (int)p;
                
            }
        
            while (m!=tracker) {
                if (i%2==0){
                    if(m==cow){
                        break;
                    }
                m=m+1;  
                counter=counter+1;
            }if(i%2==1){
                if(m==cow){
                        break;
                    }
               m=m-1;
               counter=counter+1;
            }
            }
           
        
    }
    out.println(counter);
    out.close();
        
        
    }
}
