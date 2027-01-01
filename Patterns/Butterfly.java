public class Butterfly{

  public static void main(String args[]){

     int x=5;

     for(int i=1;i<=x;i++)
     {
       for(int j=1;j<=i;j++){
         System.out.print("* ");
       }
   
       int spaces=2*(x-i);
       for(int k=1;k<=spaces;k++){
          System.out.print("  ");
       }
      
       for(int n=1;n<=i;n++){
         System.out.print("* ");
       }
       System.out.println();
     } 
     for(int i=x;i>=1;i--)
     {
       for(int j=1;j<=i;j++){
         System.out.print("* ");
       }
       
       int spaces = 2*(x-i);
       for(int k=1;k<= spaces;k++){
          System.out.print("  ");
       }

       for(int n=1;n<=i;n++){
         System.out.print("* ");
       }
       System.out.println();
    } 
             
  }

}
/*

  *		    *
  * *  		  * *
  * * *         * * *
  * * * *     * * * *
  * * * * * * * * * *
  * * * * * * * * * *          
  * * * *     * * * *
  * * *         * * *
  * *             * *
  * 		    *
  
*/