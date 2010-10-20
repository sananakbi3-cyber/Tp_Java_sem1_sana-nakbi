import java.util.StringTokenizer;
public class Tokenizer {
    public static void main(String[] args) {
        String text1="Bonjour les etudients,Biennvenue en Java !";
        StringTokenizer st1=new StringTokenizer(text1);
        System.out.println("Decoupage du texte en mots:");
        while(st1.hasMoreTokens()){
            System.out.println(st1.nextToken());

        } System.out.println("le text prncipale est : "+text1);






    }
    
}
