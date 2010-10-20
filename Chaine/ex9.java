import java.util.Scanner;
public class ex9 {
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
        System.out.print("Veuillez saisir vos cordonnes séparées par des virgules:");
        String text = sc.nextLine();
        int v1=text.indexOf(',');
        int v2=text.indexOf("," ,v1+1);
        int v3=text.indexOf(",",v2+1);
        int v4 =text.indexOf(",",v3+1);
        int v5= text.indexOf(",",v4+1);
         int v6=text.indexOf(",",v5+1);
        String nom=text.substring(0, v1).trim();
        String prenom=text.substring(0, v1).trim();
        String cin=text.substring(v1+1,v2).trim();
        String date=text.substring(v2+1,v3).trim();
        String ville=text.substring(v3+1,v4).trim();
        String specialite=text.substring(v5+1,v6).trim();
        String annee=text.substring(v6+1).trim();
        StringBuffer affichage=new StringBuffer();
        affichage.append("Vos coordonnes\n");
        affichage.append("Vos nom" +   nom     + "\n" );
        affichage.append("Vos prenom " +  prenom        + "\n" );
        affichage.append("Vos CIN" +   cin      + "\n" );
        affichage.append("Vos Date"  +    date  + "\n" );
        affichage.append("Vos  ville   "+ ville     + "\n" );
        affichage.append("Vos speacialite "+ specialite  +"\n" );
        affichage.append("Vos  année"+annee+ "\n");
        System.out.println(affichage.toString());
        sc.close();












        
    }
}
