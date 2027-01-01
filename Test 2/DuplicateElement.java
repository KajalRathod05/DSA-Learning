public class DuplicateElement{

  public static void main(String args[]){
  

     int a[] = {6,6,4,5,8,9,3,1,2,2};

     for(int i=0;i<a.length;i++){
     
      boolean isDuplicate = false;
      for(int j=0;j<i;j++){
                  
         if(a[i] == a[j])
         {
            isDuplicate = true;
    	    break;        
         }
      }
      if(!isDuplicate)
      System.out.print(a[i]+" ");

     }          
    
  }

 }