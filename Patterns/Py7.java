public class Py7{

public static void main(String args[]){

  
    for(int i=1;i<=5;i++){
      
      for(int j=4;j>=i;j--){
        System.out.print("  ");
      }
      int count=1;
      for(int k=1;k<=i;k++){
        System.out.print(count++ +" ");
      }
      count=i-1;
      for(int m=1;m<i;m++){
        System.out.print(count-- +" ");
      }
      System.out.println();
    }
    for(int i=1;i<=4;i++){
      for(int j=1;j<=i;j++){
       System.out.print("  ");
      }
      int count=1;
      for(int k=4;k>=i;k--){
        System.out.print(count++ +" ");
      }
      count = 4-i;
      for(int m=4;m>i;m--){
        System.out.print(count-- +" ");
      }
     System.out.println();
    }
     

}


}

/*

        1
      1 2 1
    1 2 3 2 1
  1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1
  1 2 3 4 3 2 1
    1 2 3 2 1
      1 2 1
        1

*/