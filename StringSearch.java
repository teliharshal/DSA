//String search
public class StringSearch {
    public static void main(String[] args) {
        String name = "Harshal";
        char ch = 'o';
        System.out.println(StringSearch_(name,ch));
    }
    static boolean StringSearch_(String name, char ch){
       if(name.length() == 0){
           return false;
       }

       for(int i=0;i<name.length();i++){
            if(ch == name.charAt(i)){
                return true;
            }
       }
       return false;
    }
}
