import java.io.*;
import java.util.Scanner;

public class blockgame {
    public static void main(String[] args)throws IOException {
        //Scanner scanner = new Scanner(new File("blocks.in"));
        //PrintWriter out = new PrintWriter("blocks.out");
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        String[] words = new String[2*x];
        for(int i = 0; i < 2*x ; i++){
            words[i] = scanner.next();
            
        }
        System.out.println("\n");
        for(int i = 0; i < 2*x ; i++){
            System.out.println(words[i]);
            
        }

        int[] a = new int[26];
        int[] b = new int[26];
        int[] fin = new int[26];
        for(int i = 0; i < 2*x ; i+=2){
            for(int j = 0; j < words[i].length(); j++){
                a[words[i].charAt(j)-'a']++;
            }
            for(int j = 0; j < words[i+1].length(); j++){
                b[words[i+1].charAt(j)-'a']++;
            }
            for(int k = 0; k<26;k++){
            fin[k] = fin[k] + Math.max(a[k],b[k]);
            a[k]=0;
            b[k]=0;
        }


        }
        for(int k = 0; k<26;k++){
            System.out.println(fin[k]);

        
    }
}
}
