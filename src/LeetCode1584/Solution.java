package LeetCode1584;

class Solution {
    // Prim's algorithm
    // points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
    // This can be solved by calculating from 0th position, from that position we calculate the distance between all
    // the nodes. We will select the smallest one, then we do the same for the next one, and so on.

    // * We need to check there are no cycles (HashSet)
    // * Make sure that every single node we calculate the distance with all remaining nodes and sort all the distances
    // (MinHeap [distance, point])
    // *** Basically each time that we evaluate a node we are using BFS
    public int minCostConnectPoints(int[][] points) {
        
    }
}