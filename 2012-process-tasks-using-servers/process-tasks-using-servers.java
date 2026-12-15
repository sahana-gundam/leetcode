class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;
        PriorityQueue<int[]> free = new PriorityQueue<>((a,b)->{
            if(a[0] != b[0]){
                return a[0]-b[0];
            }
            return a[1]-b[1];
        });
        PriorityQueue<long[]> busy = new PriorityQueue<>((a,b)->{
          return Long.compare(a[0],b[0]);
        });
        for(int i=0;i<n;i++){
            free.offer(new int[]{servers[i],i});
        }
        int[] ans = new int[m];
        long currtime =0;
        for(int j=0;j<m;j++){
            currtime = Math.max(currtime,j);
            if(free.isEmpty()){
                currtime = busy.peek()[0];
            }
            while(!busy.isEmpty() && busy.peek()[0] <= currtime){
                long[] finished = busy.poll();
                free.offer(new int[]{(int)finished[1],(int)finished[2]});
            }
            int[] best = free.poll();
            ans[j] = best[1];
            busy.offer(new long[]{currtime + tasks[j],best[0],best[1]});
        }
        return ans;
    }
}