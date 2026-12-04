package LeetCode743;

class Solution {
    // [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
    // Here it means [X,Y,T] -> X is node 1, Y is node 2 and T is the time we need to reach from X to Y
    // n is the number of nodes, and k is our starting point
    // (1) <- (2) -> (3) -> (4)
    // We will return the min that takes us to visit all possible nodes
    // 2 is our answer

    // We can use this as a graph problem
    // We can use and Adjacency Matrix
    // We will sort in order to have min time possible
    // (3) <-2- (2) -3-> (1)
    // (3) -6-> (1)
    // (3) -3-> (4) -5-> (1)
    // | Nodes | Distance     |
    // | 2     | (3,2), (1,3) |
    // | 3     | (4,3), (1,6) |
    // | 4     | (1,5         |
    // | 1     |              |
    // We can create an array of size n + 1 for each node
    // We are just going to populate the array once we find a path to reach to that node
    // and if we cannot find we will return -1
    // k = 2
    // | 0 | 1 | 2 | 3 | 4 |
    // | x | 3 | 0 | 2 | 5 |
    // After finish all the values within HM using PQ we will check the greater value and that's our answer

    // Time: O ((n x e) log n); space: o(v x e)
    public int networkDelayTime(int[][] times, int n, int k) {
        
    }
}