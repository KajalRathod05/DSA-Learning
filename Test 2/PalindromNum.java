import java.util.*;
public class PalindromNum{

   
   public static boolean isPalindrom(int num){

   int num1=num;
   int res= 0;
   while(num>0){

     int r=num%10;
     res= res * 10 + r;
     num = num/10;
   }
   if(res==num1)
   return true;
   else return false;
  }

  public static void main(String args[]){
  
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter number");
    int num = sc.nextInt();
    
    if(isPalindrom(num)) 
    {
     System.out.println("Number is Palindrom: "+num);
    }else{
     System.out.println("Number is Not Palindrom: "+num);
    }

  }

}