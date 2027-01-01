public class StringPermutations {

    
    public static void main(String[] args) {
        
        String str = "abc";
        printPermutations(str, "");

    }

    public  static  void  printPermutations(String str, String permutation){

        if(str.length()==0){
            System.out.println(permutation);
            return ;
        }
        for(int i=0;i<str.length();i++){

            char currChar = str.charAt(i);//a,b
            String newString = str.substring(0,i) + str.substring(i+1);//""+bc, a+c
            printPermutations(newString, permutation + currChar);//bc,""; ac, b
        }
        
    }
}