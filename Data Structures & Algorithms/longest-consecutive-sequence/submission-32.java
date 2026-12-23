class Solution {

/*

         2  20  4  10  3  5 
         ^
         0   1  2   3  4  5
current=5

time: O(n)
space: O(n)

*/

public int longestConsecutive(int[] nums) {
	int record = 0;
	Set<Integer> unique = this.initUniqueValues(nums);

	for(int num: unique) {
		if(unique.contains(num - 1)) {
			continue;
		}
	
		int current = num;
		while(unique.contains(current + 1)) {
			current++;
		}
		record = Math.max(record, current - num + 1);
		
	}
	
	return record;
}


private Set<Integer> initUniqueValues(int[] nums) {
	Set<Integer> unique = new HashSet<>();

	for(int num: nums) {
		unique.add(num);
	}
	
	return unique;
}

}
