public class Fibonacci{

  public static void main(String args[]){
  
    
     int num1=0;
     int num2=1;
     System.out.print(num1+" "+num2);//0 1
          
    for(int i=1;i<=10;i++){
      
      int temp= num1 + num2;
      System.out.print(" "+temp);//1      
      num1=num2;
      num2=temp;
    }
  }

 //0 1 1 2 3 5 8
}