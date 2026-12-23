class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> constraints = initConstraintsMap(prerequisites);
        Set<Integer> path = new HashSet<>();
        
        for(int i = 0; i < numCourses; i++) {
            if (!dfs(i, constraints, path)) {
                return false;
            }

        }

        return true;
    }

    // 0, 1
    // 0, 2
    // 1,2
    // 2 -> 1 -> 0
    // {[0,(1,2)], [1,(0,2)]}
    //[0,1]
    private boolean dfs(int course, Map<Integer, List<Integer>> constraints, Set<Integer> path) {
        if (path.contains(course)) {
            return false;
        }
        if (!constraints.containsKey(course)) {
            return true;
        } 

        path.add(course);
        
        for(int courseToDoBefore : constraints.get(course)) {
            if (!dfs(courseToDoBefore, constraints, path)) {
                return false;
            }
        }
        path.remove(course);
        constraints.put(course, new ArrayList<>());
        return true;
    }



    private Map<Integer, List<Integer>> initConstraintsMap(int[][] prerequisites) {
        Map<Integer, List<Integer>> constraints = new HashMap<>();

        for(int[] courses : prerequisites) {
            constraints.putIfAbsent(courses[0], new ArrayList<>());
            constraints.get(courses[0]).add(courses[1]);
        }

        return constraints;
    }
}






























































// //BrainStorming
// numCourses, the number of the classes ?

//    numCourses = 3 prerequisites = [0,1],[1,2][0,2],
// 		    ^

// // using a tree ?
// // using a Map <Integer, list<Integer> => {0, (1,2)} {1, (2)} {2, ()} not working efficiently
// // if two courses are each other required to be done before, it's false

            


//          0
//         / \
//        1 - 2

//          1
//           \
//            2


// If two nodes are connected to each other, it's false

// [0,1],[1,0]


// 	0
// 	 \
// 	  1

// 	1
// 	 \
// 	  0

// Running through the prerequisites create a map Map <Integer, list<Integer>
// I can compare the number of keys of my map and the numCourses, to see if there is courses free to do when we want
// I can construct my graph, by running through my map and using a dfs or Bfs. when a do the lap i take in parameter the previous value, if the previous is value of current key i now there is a circuled connexion and so it's false;

// {0, (1,2)} {1, (2)} {2, ()}

// Node {
// int val;
// List<Node>

// Node() {}


// }



// // After brainstorming and checking the hints




// - I'm running through my prerequiresites to create a map Map<Integer, List<Integer>>, I instanciate an HashSet<Integer> ou un tableau de size of nb courses element.

// Map<...> map
// int[] path

// for(int i = 0 ; i < nbCourses;i++) {
// 	if (!this.dfs(i, map, path)) {
// 		return false;
// 	}
// }

// return true;





// dfs methode:


// if already in my set return false;

// I get the edges of my current node in my map and i loop on each value, add the current val node in the set and call my dfs on each node recursively;

// after my loop i remove from the map my edge, remove my current node from the set and
//  return true;

// if at any moment i have a false, i return false until that go back to the top


















