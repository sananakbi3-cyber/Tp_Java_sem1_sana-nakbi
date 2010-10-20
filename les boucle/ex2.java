import java.util.Scanner;
public class ex2 {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("donner un entier ente 1 et 12");
        int m;
        do m=scanner.nextInt();
        while((m>12)|(m<1));
        switch(m){
            case 12,1,2:
            System.out.println("hivier");
            break;
            case 3,4,5:
            System.out.println("printemps");
            break;
            case 6,7,8:
            System.out.println("été");
            break;
            case 9,10,11:
            System.out.println("autaum");
            default:
            System.out.println("saisir non valide");
            break;
            
        }
    }


    }

    

