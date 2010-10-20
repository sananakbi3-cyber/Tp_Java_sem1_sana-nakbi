import java.util.Scanner;
public class saisbuffer {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Veuillez saisir une phrase :"); 
    String ch2=sc.nextLine();
    StringBuffer ch=new StringBuffer(ch2);
    System.err.println("le contenu du StringBuffer est :"+ch);
    sc.close();

}
}