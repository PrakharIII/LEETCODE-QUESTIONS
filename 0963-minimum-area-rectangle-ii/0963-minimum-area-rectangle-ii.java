class Solution {
    public double minAreaFreeRect(int[][] p) {
        double ans = Double.MAX_VALUE;
        Set<String> s = new HashSet<>();
        for (int[] a : p) s.add(a[0]+","+a[1]);

        for (int[] a : p)
        for (int[] b : p)
         for (int[] c : p) {
        long x=b[0]-a[0], y=b[1]-a[1];
        long u=c[0]-a[0], v=c[1]-a[1];
        long area=Math.abs(x*v-y*u);

             if (area > 0 && x*u+y*v==0 &&
          s.contains((b[0]+c[0]-a[0])+","+
              (b[1]+c[1]-a[1])))
                      ans=Math.min(ans,area);
                } 
        return ans==Double.MAX_VALUE ? 0 : ans;

    }
}