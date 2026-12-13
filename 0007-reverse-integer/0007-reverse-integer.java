class Solution {
    public int reverse(int x) {
        
        int num=Math.abs(x);
        boolean negative = x<0?true:false;
        int rev=0;
        while(num>0){
            int lastd=num%10;
            rev=rev*10+lastd;
            num/=10;
        }

        if(negative){
            return (int)rev*-1;
        }else{
            return (int)rev;
        }
    }
}