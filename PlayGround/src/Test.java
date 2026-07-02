public class Test {
    static void main() {
        String word = "AppDle";
        System.out.println(rightWord(word));
    }
    static boolean allCapital(String str){
       for(char ch : str.toCharArray()){
           if(ch < 'A' || ch > 'Z'){
               return false;
           }
       }
       return false;
    }
    static boolean allSmall(String str){
        for(char ch : str.toCharArray()){
            if(ch < 'a' || ch > 'z'){
                return false;
            }
        }
        return false;
    }
    static boolean rightWord(String word){
        if (allCapital(word) || allSmall(word) || allSmall(word.substring(1))) return true;
        else return false;
    }
}
