public class StringAllSubsequence {
    
    public static void main(String[] args) {
        
        String str = "abc";

        subsequences(str, 0, "");
    }

    public static void subsequences(String str, int idx, String newString){

        if(idx == str.length()){
            System.out.println(newString);
            return ;
        }
         char current = str.charAt(idx);      
         //To be
        subsequences(str, idx+1, newString+current);
         
        //Not to be
        subsequences(str, idx + 1, newString);
         

    }
}
