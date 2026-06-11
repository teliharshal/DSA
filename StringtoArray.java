import java.util.Arrays;
//string to array and array to String
public class StringtoArray {
    public static void main(String[] args) {
        String str = "Harshal";
        char[] dh = {'d','h','a','v','a','l'};
        char[] ch = str.toCharArray();
        System.out.println(Arrays.toString(ch));
        String dha = new String(dh);
        System.out.println(dha);
    }
}
