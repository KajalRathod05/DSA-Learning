import java.util.*;
public class ReverseString{

public static String StringReverse(String s){

 //StringBuilder reverse =new StringBuilder(s).reverse();
 /*for(int i=s.length()-1; i>=0; i--){
   reverse += s.charAt(i);
 }*/
  return new StringBuilder(s).reverse().toString();
}

public static void main(String args[]){

 Scanner sc = new Scanner(System.in);

 System.out.println("Enter String");
 String s= sc.next();

 System.out.println("Reverse String: "+StringReverse(s));
  
}


}