public class NumberPyramid2 {
    
    public static void main(String[] args) {
        
        int n=9;

        for(int i=n;i>=1;i--){//9,8

            for(int j=i;j>=1;j--){//9,8

                if(j>5){
                    if (j == 9) {
                        System.out.print("6 ");
                    } else if (j == 8) {
                        System.out.print("8 ");
                    } else if (j == 7) {
                        System.out.print("7 ");
                    } else if (j == 6) {
                        System.out.print("9 ");
                    }               
                    
                }else{
                    System.out.print(j + " ");
                }
                
            }
            System.out.println();
        }
    }
}
/*

6 8 7 9 5 4 3 2 1
8 7 9 5 4 3 2 1
7 9 5 4 3 2 1
9 5 4 3 2 1
5 4 3 2 1
4 3 2 1
3 2 1
2 1
1

*/
