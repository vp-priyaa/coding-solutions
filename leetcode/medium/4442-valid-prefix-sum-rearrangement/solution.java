class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long total = 0;
        for(int x:nums) total+=x;
        if(total==k) return new int[0];

        Arrays.sort(nums);
        long pre = 0;
        int idk = -1;
        for(int i=0;i<n;i++){
            pre+=nums[i];
            if(pre==k){
                idk =i;
                break;
            }
            if(pre > k){
                break;
            }
        }

            if(idk==-1){
                return nums;
            }

            int v=nums[idk];

            for(int j=idk+1;j<n;j++){
                if(nums[j]!=v){
                    int t = nums[idk]; nums[idk]=nums[j];nums[j]=t;
                    return nums;
                }
            }

        
            for(int j=idk-1;j>=0;j--){
                if(nums[j]<v){
                    int t = nums[j]; nums[j]=nums[n-1];nums[n-1]=t;
                    return nums;
                }
            }
            return new int[0];
    }
}