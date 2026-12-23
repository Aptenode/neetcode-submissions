class Solution {

/*     
    time: O(n)
    space: O(n)

2,20,10,3,4,5
            ^

[2,20,10,3,4,5]


*/

public int longestConsecutive(int[] nums) {   

	Set<Integer> uniques = initUniquesSet(nums);
	int maxLength = 0;
	
	for(int num : uniques) {
		if(uniques.contains(num - 1)) {
			continue;
		}

		int current = num;
		while(uniques.contains(current + 1)) {
			current++;
		}
		maxLength = Math.max(maxLength, current - num + 1);
	}
	
	return maxLength;
}

private Set<Integer> initUniquesSet(int[] nums) {
	Set<Integer> uniques = new HashSet<>();

	for(int num : nums) {
		uniques.add(num);
	}
	
	return uniques;
}
}
