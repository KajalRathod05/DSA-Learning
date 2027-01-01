import java.util.Scanner;

public class FindElementInArray {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int numbers[][] = new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                numbers[i][j] = sc.nextInt();
            }
        }

        int element = sc.nextInt();

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){

                if(numbers[i][j] == element){
                    System.out.println("Indexes: "+i+","+j);
                }
            }
        }
    }
}
