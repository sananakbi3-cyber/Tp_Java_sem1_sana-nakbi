import java.util.Scanner;
public class ex8 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enterz une phrase :");
        String phrase=sc.nextLine();
        int nbmot=0;
        StringBuffer motsSepares=new StringBuffer();
        String motActuel="";
        for(int i=0;i<phrase.length();i++) {char c=phrase.charAt(i) ;
            if(c==' ' || c=='\t'){ 
                if(motActuel.length()>0){nbmot++;
                    motsSepares.append(motActuel);
                    motsSepares.append("\n");
                    motActuel="";
                }
            }
            else{ motActuel+=c;}}
            if(motActuel.length()>0){nbmot++;
                motsSepares.append(motActuel);
                motsSepares.append("\n");
            }
            StringBuffer res=new StringBuffer();
            res.append("nombre otale de mots:");
            res.append(nbmot);
            res.append("\n\nMots des phrases :\n");
            res.append(motsSepares.toString());
            System.out.println(res.toString());
            sc.close();
        }

}
