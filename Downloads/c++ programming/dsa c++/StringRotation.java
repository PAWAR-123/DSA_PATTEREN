public class StringRotation {
public static boolean isRotation(String s1, String s2){
if(s1.length() !=s2.length() || s1.length()==0){
    return false;
}
String concated=s1+s2;
return concated.contains(s2);

}


    public static void main(String[] args) {
      System.out.println(  isRotation("vikas", "vikas"));
    }
    
}
