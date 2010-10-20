public class ex7 {
        public static void main(String[] args) {
        int nombre=12345;
        String ch1=String.valueOf(nombre);
        StringBuffer message=new StringBuffer();
        message.append(nombre);
        message.append("\nchaine convertie :");
        message.append(ch1);
        System.out.println(message.toString());


        }
}
