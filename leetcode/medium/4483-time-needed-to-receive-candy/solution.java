class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int n = numAdults;
        int m = numChildren+1;
        int t = 0;
        while(true){
            int n1 = Math.min(n,4);
            int m1 = Math.min(m,8);

            int leftn=4-n1;
            int leftm=8-m1;

            n1+=Math.min(n-n1,leftm);
            m1+=Math.min(m-m1,leftn);

            n-=n1;
            m-=m1;

            if(m<=0)return t;
            t+=5;
        }
    }
}