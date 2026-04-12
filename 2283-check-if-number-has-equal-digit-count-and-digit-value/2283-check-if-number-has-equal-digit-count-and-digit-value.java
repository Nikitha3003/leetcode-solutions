class Solution {
    public boolean digitCount(String num) {
        int[] arr=new int[10];
        int n=num.length();
        for(int i=0;i<n;i++){
         int digit=num.charAt(i)-'0';
         arr[digit]++;
        }
        for(int i=0;i<n;i++){
            int expected=num.charAt(i)-'0';
            if(arr[i]!=expected){
                return false;
            }
        }
       return true; 
        
    }
}