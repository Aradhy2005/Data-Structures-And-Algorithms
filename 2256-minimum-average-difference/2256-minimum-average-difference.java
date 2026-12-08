class Solution {
    public int minimumAverageDifference(int[] nums) {

        long ans = Long.MAX_VALUE;
        int best = 0;
        int n=nums.length;

        long[] prefix = new long[nums.length];
        long[] suffix = new long[nums.length];

        prefix[0]=nums[0];
        suffix[nums.length-1]=nums[nums.length-1];

        for(int i=1;i<nums.length;i++)
        {
            prefix[i]=prefix[i-1]+nums[i];
        }

        for(int j=nums.length-2;j>=0;j--)
        {
            suffix[j]=suffix[j+1]+nums[j];
        }

        for(int i=0;i<nums.length;i++)
        {
            long leftAvg = prefix[i]/(i+1);
            int rightCount = n-i-1;
            long rightAvg = (rightCount==0)?0:suffix[i+1]/rightCount;

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff<ans)
            {
                ans=diff;
                best = i;
            }
        }
        
        return best;
    }
}