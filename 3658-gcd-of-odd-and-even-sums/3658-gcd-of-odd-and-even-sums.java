class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumOdd=0,sumEven=0;
        for(int i=1;i<=n;i++){
                sumEven+=(2*i);
                sumOdd+=(2*i-1);
            }
        while(sumEven!=0){
            int temp=sumEven;
            sumEven=sumOdd%sumEven;
            sumOdd=temp;
        }
        return sumOdd;
    }
}