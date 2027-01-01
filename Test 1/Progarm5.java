/*
    1
   121
  12321
 1234321
123454321

*/

public class Progarm5{

   public static void main(String args[]){

   
    for(int i=1;i<=5;i++){

      for(int m=4;m>=i;m--){
        System.out.print(" ");
      }
      int count=1;
      for(int j=1;j<=i;j++){
       System.out.print(count++);
      }
      count=i-1;

      for(int k=1;k<i;k++){
       System.out.print(count--);
      }         
      System.out.println();
    }

  }

}