public class RemoveStringDuplicates {
    
    public static boolean arr[] = new boolean[26];

    public static void removeDupicates(String str, int idx, String newString){

        if(idx == str.length()){
            System.out.println(newString);
            return; 
        }

        char current = str.charAt(idx);
        if(arr[current - 'a']){
             removeDupicates(str, idx+1, newString);
        }else{
           newString += str.charAt(idx);
           arr[current - 'a'] = true;
            removeDupicates(str, idx + 1, newString);
        }
    }
    public static void main(String[] args) {
        
        String str = "abbcda";

        removeDupicates(str, 0, "");
    }
}
