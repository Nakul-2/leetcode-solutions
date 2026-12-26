class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        Arrays.fill(arr , false);

        for(int i=0; i<bulbs.size(); i++){
           int idx = bulbs.get(i);

           if(arr[idx] == true){
              arr[idx] = false;
           }else{
            arr[idx] = true;
           }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=1; i<arr.length; i++){
            if(arr[i]){
               ans.add(i);
            }
        }

        return ans;
    }
}