public class SumOfNumbers{

    public static void main(String[] args) {
        
        int n=1;

        System.out.println(sum(n));
    }

     
    public static int sum(int n){

        if(n>100)
            return 0;
        else
        return n + sum(n +1);
    }
}