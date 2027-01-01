public class PowerCalculation {
    
    public static void main(String[] args) {
        
        //x^n
        int x=2;
        int n=5;
        System.out.println("Ans:"+ calcuPower(x,n));

    }

    public static int calcuPower(int x,int n){

        if(n==0){ //Base case 1
            return 1;
        }
        if(x==0){ // base case 2
            return 0;
        }
       /*
        * int xPownm1 = calcuPower(x,n-1);
        * int xPown = x * xPownm1;
        * return xPown;
        */

       //stack height log n
       if(n%2==0)// even power
         return calcuPower(x, n / 2) * calcuPower(x, n / 2);
       else // odd power
           return calcuPower(x, n / 2) * calcuPower(x, n / 2) * x;
        
    }
}
