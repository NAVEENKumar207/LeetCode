class Solution {
    public boolean isHappy(int n) {
        while(n!=1&&n!=4){
            int power = 0;
            while(n!=0){
                int temp=n%10;
                power=power+(temp*temp);
                n=n/10;
            }
            n=power;
        }
        if(n==1){
            return true;
        }else{
            return false;
        }
    }
}