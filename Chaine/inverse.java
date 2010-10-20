import java.util.Scanner;
public class inverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("donner les mots");
        String ch=sc.nextLine();
        String ch2="";
        for(int i=0;i<ch.length();i++){
            ch2=ch.charAt(i)+ch2;

        }
      if(ch.equals(ch2)){
    System.out.println("palindromme");
      }
       else{ System.out.println("n'est pas palindromme");}
  sc.close();

    }
    
}
