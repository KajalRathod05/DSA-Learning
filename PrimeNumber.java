import java.util.*;
public class PrimeNumber
{

public static String IntegerReverse(int num){

  int count=0;
  if(num!=0){
  //456
   for(int i=1; i<=num;i++){
     if( num%i==0 && num%num==0){
      count++;
     }
   }
  }
 System.out.println("count::"+count);

 if(count>2){
  return "Number "+num+" is not Prime";
 }else{
  return "Number "+num+" is Prime";
 }

}

public static void main(String args[]){

 Scanner sc = new Scanner(System.in);

 System.out.println("Enter Number");
 int num= sc.nextInt();

 System.out.println(IntegerReverse(num));
  
}


}