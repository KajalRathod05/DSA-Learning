public class FindOccurences {
    
    public static int first = -1;
    public static int last = -1;

    public static void main(String[] args) {
        
        String str = "abadbadabaacda";

        findOccurences(str, 0, 'a');

    }

    public static void findOccurences(String str, int index, char elmt){

         if(index == str.length()){
            System.out.println("First:"+first);
            System.out.println("Last:" + last);
            return;
         }
         char currentChar =  str.charAt(index);
         if(currentChar == elmt){
            if(first == -1){
                first = index;
            }
            else{
                last = index;
            }
         }
         findOccurences(str, index+1, elmt);
    }
}
