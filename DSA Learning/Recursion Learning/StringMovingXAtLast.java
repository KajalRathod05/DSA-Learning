public class StringMovingXAtLast {
    
    public static void main(String[] args) {
        
        String str = "xabxxcdxf";      
        moveXString(str, 0, 0, "");
    }

    public static void moveXString(String str, int index, int count, String newString){
      
        if(str.length() == index){
            for(int x=1;x<=count;x++){
               newString += 'x' ;
            }
            System.out.println(newString);
            return;        
        }

        if(str.charAt(index) == 'x'){
            count++;
            moveXString(str, index + 1, count, newString);
        }
        else{     
            newString +=  str.charAt(index);
            moveXString(str, index + 1, count, newString);
        }
        
    }
}
