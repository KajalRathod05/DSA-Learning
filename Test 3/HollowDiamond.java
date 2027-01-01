public class HollowDiamond {

    public static void main(String[] args) {
        
        int n = 5;

        for(int i=1;i<=5;i++){

            for(int j=n-1;j>=i;j--){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){

                if(j==1)
                  System.out.print("* ");
                else
                  System.out.print("  ");
            }
            for(int j=2;j<=i;j++){
              if(j==i)
                System.out.print("* ");
              else
                System.out.print("  ");
            }
            System.out.println();

        }
        for (int i = n-1; i >= 1; i--) {

          for (int j = n - 1; j >= i; j--) {
            System.out.print("  ");
          }
          for (int j = 1; j <= i; j++) {
            if (j == 1)
              System.out.print("* ");
            else
              System.out.print("  ");
          }
          for (int j = 2; j <= i; j++) {
            if (j == i)
              System.out.print("* ");
            else
              System.out.print("  ");
          }
          System.out.println();

        }
        
    }
    
}

/*

        *
      *   *
    *       *
  *           *
*               *
  *           *
    *       *
      *   *
        *


*/