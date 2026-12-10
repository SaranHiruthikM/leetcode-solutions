class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int operation[] : operations){
            int toFind = operation[0];
            int toChange = operation[1];

            int idx = map.get(toFind);
            nums[idx] = toChange;
            map.put(nums[idx], idx);
        }

        return nums;
    }
}