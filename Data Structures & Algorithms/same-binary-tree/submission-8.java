class Solution {

/*

I'm thing of running through each nodes of the to tree at the same time, and compare their values, if the two node are different i'm gonna return false, true otherwise.


time: O(n) we are going to run through all the nodes of the trees once.
space: O(n) we are going to have the height of the tree as call in the call stack in worst case. And O(h) = O(n).

*/


/*

                    1                 1
                  /   \             /   \
                 2     3           3     2 

*/


public boolean isSameTree(TreeNode p, TreeNode q) {
 	if(p == null && q == null) {
		return true;
	} else if(p == null || q == null || p.val != q.val) {
		return false;
	}

	return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
}
}