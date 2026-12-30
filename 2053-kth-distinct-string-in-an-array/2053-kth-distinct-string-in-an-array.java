class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans ="";
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int count=0;
        for(int i=0;i<arr.length;i++){
            
            if(map.get(arr[i])==1){
                 count++;
                 if(count==k){
                    return arr[i];
                 }
            }
        }
        return ans;
    }
}