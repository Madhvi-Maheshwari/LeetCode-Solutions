class Solution {
    public int reverse(int x) {
        int n=0;
        if(x<0){
            x = (-1)*x;
             while(x>0){
            int r = x%10;
            n = n*10+r;
            x/=10;
        }
        if(n > Integer.MAX_VALUE || n < Integer.MIN_VALUE){
        return 0;
      } 
        return (-1)*n;
        }
        else{
        while(x>0){
            int r = x%10;
            n = n*10+r;
            x/=10;
        }
         if(n > Integer.MAX_VALUE || n < Integer.MIN_VALUE){
        return 0;
      } 
        return n;
        }
    }
}