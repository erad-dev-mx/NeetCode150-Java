package LeetCode1584;

import java.util.PriorityQueue;

class Solution {
    // Prim's algorithm - Minimum Spanning Tree
    // points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
    // This can be solved by calculating from 0th position, from that position we calculate the distance between all
    // the nodes. We will select the smallest one, then we do the same for the next one, and so on.

    // * We need to check there are no cycles (HashSet)
    // * Make sure that every single node we calculate the distance with all remaining nodes and sort all the distances
    // (MinHeap [distance, point])
    // *** Basically each time that we evaluate a node we are using BFS
    // Time: o(n^2 log n) - Space: o(n^2)
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        PriorityQueue<Point> pq = new PriorityQueue<>((a, b) -> a.distance - b.distance);
        boolean[] inMST = new boolean[n];

        // Start with the first point
        pq.offer(new Point(0, 0));

        int minCost = 0;
        int pointsConnected = 0;

        while (pointsConnected < n) {
            Point current = pq.poll();
            if (inMST[current.index]) continue;
            inMST[current.index] = true;
            minCost += current.distance;
            pointsConnected++;

            for (int i = 0; i < n; i++) {
                if (!inMST[i]) {
                    int distance = Math.abs(points[current.index][0] - points[i][0]) + Math.abs(points[current.index][1] - points[i][1]);
                    pq.offer(new Point(i, distance));
                }

            }
        }

        return minCost;
    }

    static class Point {
        int index;
        int distance;

        Point(int index, int distance) {
            this.index = index;
            this.distance = distance;
        }
    }
}