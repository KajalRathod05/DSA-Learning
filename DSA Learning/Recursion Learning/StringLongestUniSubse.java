import java.util.HashSet;

public class StringLongestUniSubse {
    
    static int maxLength=0;
    static String maxString = "";
    public static void main(String[] args) {
        
        String str = "aaa";
        HashSet<String> set = new HashSet<>();
        longestUniqueSeubsequences(str, 0, "", set);
        System.out.println("MaxString " + maxString);
        System.out.println("MaxLength " + maxLength);

    }

    public  static void longestUniqueSeubsequences(String str, int idx, String neString, HashSet<String> set){

        if(idx == str.length()){
            if(!set.contains(neString)){                          
                set.add(neString);

                if( neString.length() > maxLength){
                    maxLength = neString.length();
                    maxString = neString;
                }          
            }
            return;
        }
        char current = str.charAt(idx);

        //to be 
        longestUniqueSeubsequences(str, idx + 1, neString + current, set);

        //Not to be
        longestUniqueSeubsequences(str, idx + 1, neString, set);
    }
}
