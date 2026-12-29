class Solution {
    public int calculate(int mid,int[] weights){
        int c=1;
        int sum=0;
        for(int w : weights){
            if(sum + w > mid){
                c++;
                sum=0;
            }
            sum += w;
        }
         return c;
    }
    public int shipWithinDays(int[] weights, int days) {
        int min = 0;
        int max =0;
        for(int i=0;i<weights.length;i++){
            max += weights[i];
            min = Math.max(min,weights[i]);
        }
        return binarySearch( min,max,days,weights);
    }
    public int binarySearch(int low,int high,int days,int[] weights){
        int an =0;
        while(low<=high){ 
        int mid = low+(high-low)/2;
        int ans = calculate(mid,weights);
        if(ans>days){
            low = mid+1;
        }else{
            an = mid;
            high = mid-1;
        }
        }
        return an;
    }
}