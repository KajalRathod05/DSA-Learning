public class KeyPadCobinations {
    
    public  static String keyPad[] = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static void main(String[] args) {
        
        String str = "23";
        printCobinations(str, 0, "");
    }

    public  static  void printCobinations(String str, int idx, String combination){

        if(str.length() == idx){
            System.out.println(combination);
            return ;
        }
        char currChar = str.charAt(idx);//2
        String mapping = keyPad[currChar-'0'];//def

        for(int i=0;i<mapping.length();i++){

           printCobinations(str, idx + 1, combination + mapping.charAt(i) );
        }

    }

}
