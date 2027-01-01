import java.util.*;
public class PrimeNumberCount
{

static int ctr=0;
public static String PrimeNumbers(int start, int end){

  StringBuilder result= new StringBuilder();

  if(start!=0 && end !=0){
    
   for(int num=start; num<=end;num++)
    {
     if(isPrime(num)){
      ctr++;
      result.append(num).append(",");
     }
    }
  }
  return result.toString();
}

public static boolean isPrime(int num){

   int count=0;
   if(num==1 || num==0){return false;}
   if(num==2){return true;}
   if(num%2==0){return false;} 
    for(int i=3; i<= Math.sqrt(num);i +=2)
     {
      if (num % i == 0) return false;
     }

  return true;      
}

public static void main(String args[]){

 Scanner sc = new Scanner(System.in);

 System.out.println("Enter Start Number");
 int start= sc.nextInt();

 System.out.println("Enter End Number");
 int end = sc.nextInt();
 
 System.out.println("Prime Numbers are::"+PrimeNumbers(start,end));
System.out.println("Total Numbers are::"+PrimeNumberCount.ctr);
  
}


}