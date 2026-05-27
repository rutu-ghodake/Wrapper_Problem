public class Rvg {
    public static void main(String[] args) {
        String str="Java is easy";
        String words[]=str.split(" ");

        for(String w:words){
            for(int i=w.length()-1;i>=0;i--){
                System.out.print(w.charAt(i));
            }
            System.out.print(" ");
        }
    }
}