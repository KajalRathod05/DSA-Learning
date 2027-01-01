public class Py5{

public static void main(String args[]){
  
  int count=10;
  for(int i=1;i<=4;i++){
    
    for(int j=4;j>=i;j--){
     System.out.print(count--);
    }
    System.out.println();
  }   
  
   
}
}

/*

 1
 1 2
 1 2 3
 1 2 3 4
 1 2 3 4 5

 1
 2 2
 3 3 3
 4 4 4 4
 5 5 5 5 5

 1
 2 3
 4 5 6
 7 8 9 10
 11 12 13 14 15

 10987
 654
 32
 1


*/