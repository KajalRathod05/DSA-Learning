public class Program1{

  public static void main(String args[]){

   //int a[] = new int[5];
    int a[] = new int[]{2,6,3,1,7,9,8};
        
      
   int max=a[0];
   int secondMax=a[0];
   for(int i=0;i<a.length;i++){
     
      if(a[i] > max)
      {
        secondMax = max;
        max=a[i]; 
      }
      else if( a[i] > secondMax && a[i] != max ){
          secondMax = a[i]; 
      }     
   }
   System.out.println("Max Number::"+max);
   System.out.println("secondMax Number::"+secondMax);

  }

}