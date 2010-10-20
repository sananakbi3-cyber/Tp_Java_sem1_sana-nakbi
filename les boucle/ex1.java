import java.util.Scanner;
public class ex1 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double t;
        System.out.println("donner la  temperature");
        t=sc.nextDouble();

        if(t<0){
            System.out.println("la temperature est glase");
            
        }
        else if(t>100){
            System.out.println("eau");
        }
        else{System.out.println("vapeur");}
    }}