class Solution {
    public int peakIndexInMountainArray(int[] arr) {
       int ans =  binarySearch(arr,1,arr.length-2);
       return ans;
    }
    public int binarySearch(int[] a,int low,int high){
        int ans=0;
        while(low<=high){ 
        int mid = low+(high-low)/2;
        if(a[mid]>=a[mid+1] && a[mid]>=a[mid-1]){
             return mid;
        }
        else if(a[mid]>=a[mid+1]){
            ans = mid;
            high = mid-1;
        }else if(a[mid]>=a[mid-1]){
            ans = mid;
            low = mid+1;
        }
        }
        return ans;
    }
}