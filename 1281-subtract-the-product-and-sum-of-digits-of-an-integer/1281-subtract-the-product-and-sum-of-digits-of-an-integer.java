class Solution {
    public int subtractProductAndSum(int n) {
        int multiply=1;
        int add=0;
        while(n!=0){
            int digit=n%10;
            multiply=digit*multiply;
            add=digit+add;
            n=n/10;
        }
        return multiply-add;
    }
}