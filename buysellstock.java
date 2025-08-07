package dsamainn;

public class buysellstock {
    public static int buysellstocks(int numbers[] ){
        int bp=Integer.MAX_VALUE;
        int sp=0;
        //int profit =sp-bp;
        for(int i=0;i<numbers.length;i++){
         if(bp<numbers[i]){
            int profit=numbers[i]-bp;
              sp=Math.max(sp,profit);

        } 
        else {
            bp=numbers[i];
        }
            
        }
        
        return sp;
         }
         public static void main(String[] args) {
            int numbers[]={7,1,5,3,6,4};
            System.out.println("The maximum profit is: "+buysellstocks(numbers));

         }
}

    
    

