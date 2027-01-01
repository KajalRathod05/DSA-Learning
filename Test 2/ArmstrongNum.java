import java.util.*;
public class ArmstrongNum{

   
   public static boolean isArmstrong(int num){

   int num1=num;
   int sum= 0;
   int digits = String.valueOf(num).length();
   while(num>0){

     int r = num%10;
     sum = sum + (int)Math.pow(r,digits);
     num = num/10;
   }
   if(sum==num1)
   return true;
   else return false;
  }

  public static void main(String args[]){
  
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter number");
    int num = sc.nextInt();
    
    if(isArmstrong(num)) 
    {
     System.out.println("Number is Armstrong: "+num);
    }else{
     System.out.println("Number is Not Armstrong: "+num);
    }

  }

}