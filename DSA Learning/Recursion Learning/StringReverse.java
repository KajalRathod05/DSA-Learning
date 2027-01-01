public class StringReverse {
    
    public static void main(String[] args) {
        
        String s = "abcd";
        System.out.println("Reverse::"+reverseString(s,s.length()-1));

    }

    public static String reverseString(String s, int index){

        String reverse="";
        if(index<0)
            return "";
        reverse =  s.charAt(index) + reverseString(s, index-1);
        return reverse;
    }
}
