public class Example {
    
     public static void main(String[] args) {
        
        int num = 5;//0101
        int pos = 3;

        int bitMask= 1 << pos;

        if((num & bitMask )== 0){
            System.out.println("Bit was 0");
        }else{
            System.out.println("Bit was 1");
        }
     }
}
