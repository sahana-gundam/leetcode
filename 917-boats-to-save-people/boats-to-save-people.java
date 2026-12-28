class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left=0;
        int right=people.length-1;
        int b=0;
        while(left<=right){
              int low = people[left];
              int high = people[right];
                if((low+high)<=limit){
                    b++;
                    left++;
                    right--;
                }else if((low+high)>limit){
                                 b++;
                                 right--;
                }
        }
        return b;
    }
}