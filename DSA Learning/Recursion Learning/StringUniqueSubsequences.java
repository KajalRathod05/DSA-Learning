import java.util.HashSet;

public class StringUniqueSubsequences {
    
    public static void main(String[] args) {
        
        String str= "aaaa";

        HashSet<String> set = new HashSet<String>();
        uniqueSubsequences(str, 0, "", set);
    }

    public static void uniqueSubsequences(String str, int idx, String neString, HashSet<String> set){

          if(idx == str.length()){

            if(set.contains(neString)){
                return ;
            }else{
                System.out.println(neString);
                set.add(neString);
                return ;
            }
          }
          char current = str.charAt(idx);
          //to be
          uniqueSubsequences(str, idx+1, neString+current, set);

          //not to be
          uniqueSubsequences(str, idx + 1, neString, set);
    }
}
