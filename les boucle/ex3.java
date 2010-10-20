import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int n ;
        do{
            System.out.println("enttez un nombre compris entre 1 et 10:");
            n=scanner.nextInt();
        } while(n<1||n>10);
        System.out.println("tableau de multiplication de"+n+":");
        for(int i=1;i<=10;i++){System.out.println(n+"*"+i+"="+(n*i));}
    }
}

