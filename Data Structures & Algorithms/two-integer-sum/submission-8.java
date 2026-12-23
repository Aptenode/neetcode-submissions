class Solution {

/*     
    time: O(n)
    space: O(n)

    I'm thinking of using two pointers, but i need to sort the input first so i can loose the real indices.
    
    3,4,5,6 t=7
      ^
    0 1 2 3
diff=4
map=(3,0)

*/

public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> map = new HashMap<>();

    for(int i = 0; i < nums.length; i++) {
        int current = nums[i];
        int diff = target - current;
        if(map.containsKey(diff)) {
            int[] res = new int[] {map.get(diff), i};
            Arrays.sort(res);
            return res;
        } 
        map.put(current, i);
    }

    return new int[] {-1};
}
}
