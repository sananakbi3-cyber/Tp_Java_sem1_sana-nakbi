import java.util.Scanner;
public class ex6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("entrer the number of lines:");
        int nombreligne;
        nombreligne=sc.nextInt();
        if(nombreligne<=0){System.out.println("les nombres de lignes doit etre strictement supérieur à zero !");
    } else{
        for(int i=1; i<=nombreligne;i++){for(int j=1 ;j<=i;j++){System.out.println("*");}
    System.out.println();}
    
    }
    

    }
    
}
