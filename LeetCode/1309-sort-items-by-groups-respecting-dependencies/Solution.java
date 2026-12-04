
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1)
                group[i] = m + i;
        }
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < m + n; i++)
            groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                if (group[i] != group[j])
                    groupGraph.get(group[i]).add(group[j]);
            }
        }
        List<Integer> itemOrder = topoSort(beforeItems);
        List<Integer> groupOrder = topoSort(groupGraph);
        if (itemOrder.isEmpty() || groupOrder.isEmpty())
            return new int[0];
        int[] rank = new int[m + n];
        for (int i = 0; i < groupOrder.size(); i++)
            rank[groupOrder.get(i)] = i;
        itemOrder.sort((a, b) -> rank[group[a]] - rank[group[b]]);
        int[] result = new int[n];
        for (int i = 0; i < n; i++)
            result[i] = itemOrder.get(i);
        return result;
    }
    public List<Integer> topoSort(List<List<Integer>> graph) {
        int n = graph.size();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            indegree[i] = graph.get(i).size();
            for (int j : graph.get(i))
                adj.get(j).add(i);
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }
        List<Integer> result = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);
            for (int v : adj.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0)
                    q.add(v);
            }
        }
        if (result.size() != n)
            return new ArrayList<>();

        return result;
    }
}
