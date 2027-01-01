public class Fibonacci{

    public static void main(String[] args) {
        
        int n = 10;
        int a = 0 , b= 1;
        System.out.print(a+" "+b+" ");
        calFibonacci(a,b,n-2);
    }

    //0 1 1 2 3 5 8 ....
    public static void  calFibonacci(int a, int b, int n){
     
        if(n==0){
            return ;
        }
        int c= a + b;
        System.out.print(c+" ");       
        calFibonacci(b,c,n-1);  
    }
}