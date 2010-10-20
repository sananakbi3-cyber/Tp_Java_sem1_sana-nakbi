import java.util.Scanner;
public class ConjugaisonPremierGroupe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           String verbe="";
           boolean trouve=false;
           while(!trouve){System.out.print("entrer un verbes du premier group :");
        verbe=sc.nextLine();

    if(verbe.length()>=2){String fin=verbe.substring(verbe.length()-2);
    if(fin.equals("er")){System.out.println("ce n'est pas verve du premier group !");}
else{System.out.println("ce n'est pas verve du premier group !");}
}
String radical=verbe.substring(0,verbe.length()-2);
StringBuffer conjugaison=new StringBuffer();
conjugaison.append("conjugasion du verbe \""+verbe+"\"au present :\n");
conjugaison.append("Je" +"" +  radical  +"e\n");
conjugaison.append("tu"+ "" + radical   +"es\n");
conjugaison.append("Il/Elle"+""+  radical+  "e\n");
conjugaison.append("nous"+ "" + radical   +"ons\n");
conjugaison.append("vous"+ "" +  radical    +"ez\n");
conjugaison.append("Ils/Elles"+ "" +  radical   +"ent\n");
System.out.println(conjugaison.toString());


        } 
       sc.close();
    }}