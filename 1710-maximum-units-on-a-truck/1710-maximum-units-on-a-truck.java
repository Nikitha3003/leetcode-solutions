class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->b[1]-a[1]);
        int ans=0;
        for(int i=0;i<boxTypes.length;i++){
            int boxes=Math.min(truckSize,boxTypes[i][0]);
            ans+=boxes*boxTypes[i][1];
            truckSize-=boxes;
        }
        
       return ans; 
    }
}