public class NumberPyramid {
    
    public static void main(String[] args) {
        
        int n=5;

        for(int i=1;i<=n;i++){

            for(int j=4;j>=i;j--){
                System.out.print("  ");
            }
            int count = 1; 
            for(int j=1;j<=i;j++){
                System.out.print(count++ +" ");
            }
            count= i-1;
            for(int j=1;j<i;j++){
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

*/
