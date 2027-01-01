public class Py6{

public static void main(String args[]){
  
     
    for(int i=1;i<=5;i++){     
     int count=i;
     for(int j=1;j<=i;j++){
      
       System.out.print(count--);
       
     }
      System.out.println();
   }
   
}
}

/*

1
2 1
3 2 1
4 3 2 1
5 4 3 2 1

*/