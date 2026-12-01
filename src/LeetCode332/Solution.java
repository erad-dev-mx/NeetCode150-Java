package LeetCode332;

import java.util.List;

class Solution {
    // tickets: [[MUC, LHR], [JFK, MUC], [SFO, SJC], [LHR, SFO]]
    // (JFK) (MUC) (LHR) (SFO (SJC)
    // We can start by connecting all airports as above, that is going to be our answer
    // [[JFK, SFO], [JFK, ATL], [SFO, ATL], [ATL, JFK], [ATL, SFO]]
    // (JFK) (SFO) (ATL)
    // For this example we have many different options
    // i.g.: JFK connect with both SFO and ATL, but ATL is lexicographically smaller than SFO, that's why we are going
    // to go from JFK -> ATL
    // JFK -> ATL -> JFK -> SFO -> ATL -> SFO

    // To solve the problem we mark all the possibilities, after that we need to check which options are better to go
    // This is a Graph Problem (we have nodes and edges)
    // We will use DFS to traverse
    // Also we will use a HashMap, saving: | Node | Destinations | e.g.: | JFK | SFO -> ATL |
    // For Destinations we are using LinkedList
    // We are going to order the destinations lexicographically. e.g.: | JFK | ATL -> SFO |

    // Time: O(V x E); Space: O(V)
    public List<String> findItinerary(List<List<String>> tickets) {
        
    }
}