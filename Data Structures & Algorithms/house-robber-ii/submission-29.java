class Solution {

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}


	int rob1 = this.robNeighborhood(nums, 0, nums.length - 1);
	int rob2 = this.robNeighborhood(nums, 1, nums.length);
		
	return Math.max(rob1, rob2);
}


private int robNeighborhood(int[] cluster, int start, int end) {
	if(cluster.length == 1) {
		return cluster[0];
	} else if (cluster.length == 2) {
		return Math.max(cluster[0], cluster[1]);
	}

	int nMinus2 = cluster[start];
	int nMinus1 = Math.max(cluster[start], cluster[start + 1]);
	int bestRob = nMinus1;


	for(int i = start + 2; i < end; i++) {
		bestRob = Math.max(nMinus1, cluster[i] + nMinus2);
		nMinus2 = nMinus1;
		nMinus1 = bestRob;
	}

	return bestRob;
}
// public int rob(int[] nums) {
// 	if(nums.length == 1) {
// 		return nums[0];
// 	} else if(nums.length == 2) {
// 		return Math.max(nums[0], nums[1]);
// 	}

	

// 	int[] cluster1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
// 	int[] cluster2 = Arrays.copyOfRange(nums, 1, nums.length);

// 	int rob1 = this.robNeighborhood(cluster1);
// 	int rob2 = this.robNeighborhood(cluster2);
	
// 	return Math.max(rob1, rob2);
// }


// private int robNeighborhood(int[] cluster) {
// 	if(cluster.length == 1) {
// 		return cluster[0];
// 	} else if (cluster.length == 2) {
// 		return Math.max(cluster[0], cluster[1]);
// 	}

// 	int[] dp = new int[cluster.length];
// 	dp[0] = cluster[0];
// 	dp[1] = Math.max(cluster[0], cluster[1]);

// 	for(int i = 2; i < cluster.length; i++) {
// 		dp[i] = Math.max(dp[i - 1], cluster[i] + dp[i - 2]);	
// 	}

// 	return dp[cluster.length - 1];
// }

/*
So i'm thinking of using DP with an approach Top Down, i'm thinking of using a memoizing cache and by recursivity construct the decision tree. Because of the circular cycle i have to split the input in two 'univer' and run my dfs on both chunck.
I can do it in O(n) where n is the number of houses to rob and so O(n) + O(n) => O(2n) => O(n)
in terme of space it's O(n), O(h) is the height of the tree, and so in case where we want to rob the only one value we have the all the house so n call in the call stack. But with memoizing cache we Don't compute more than once each index so each house

*/


/*

	[3,4,3]
	 0 1 2
   c1=3,4 
   c1=4,3
*/
// public int rob(int[] nums) {
// 	if(nums.length == 1) {
// 		return nums[0];
// 	} else if (nums.length == 2) {
// 		return Math.max(nums[0], nums[1]);
// 	}
	
// 	int[] cache = new int[nums.length - 1];
// 	int[] cluster1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
// 	int[] cluster2 = Arrays.copyOfRange(nums, 1, nums.length);
//     Arrays.fill(cache, -1);
// 	int rob1 = this.dfs(cluster1, cluster1.length - 1, cache);
//     Arrays.fill(cache, -1);
// 	int rob2 = this.dfs(cluster2, cluster2.length - 1, cache);
	
// 	return Math.max(rob1, rob2);
// }


// private int dfs(int[] cluster, int index, int[] cache) {
//     if(cluster.length == 1) {
//         return cluster[0];
//     } else if(cluster.length == 2) {
//         return Math.max(cluster[0], cluster[1]);
//     }
// 	if(index < 0) {
// 		return 0;
// 	}
	
// 	if(cache[index] != -1) {
// 		return cache[index];
// 	}

// 	int rob = cluster[index] + this.dfs(cluster, index - 2, cache);
// 	int other = this.dfs(cluster, index - 1, cache);

// 	cache[index] = Math.max(rob, other);

// 	return cache[index];
// }

}
