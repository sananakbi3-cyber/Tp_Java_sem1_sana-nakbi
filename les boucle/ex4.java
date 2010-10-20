import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){
         Scanner scanner= new Scanner(System.in);
         int n ;
         do{System.out.println("entrez un entier positif");
        n=scanner.nextInt();
        }
        while(n<0);
        long factoriel=1;
        for(int i=1;i<=n;i++){factoriel*=i;}
        System.out.println(n+"!="+factoriel);
        
    }
    
}
