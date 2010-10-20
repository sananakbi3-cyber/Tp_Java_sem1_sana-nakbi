import java.util.Scanner;

public class ex44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrer une chaine (max 30 caractères) : ");
        String mot = sc.nextLine();
        StringBuffer nouveau =new StringBuffer();
        for(int i=0;i<mot.length();i++){
            char c=mot.charAt(i);
            nouveau.append((char)(c+3));
        }
System.out.println("resultat : "+nouveau.toString());
      sc.close();
    }
}