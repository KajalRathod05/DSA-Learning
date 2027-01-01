import java.util.*;
public class RevereseInteger{

public static String IntegerReverse(int num){

  int num2=num;
  int res=0;
  while(num>0){

   int digit= num%10;
   res = res*10+digit;
   num=num/10;
  }

 if(num2==res){
  return "Number "+num2+" is palindrome "+res;
 }else{
  return "Number "+num2+" is not palindrome "+res;
 }
}

public static void main(String args[]){

 Scanner sc = new Scanner(System.in);

 System.out.println("Enter Number");
 int num= sc.nextInt();

 System.out.println(IntegerReverse(num));
  
}


}