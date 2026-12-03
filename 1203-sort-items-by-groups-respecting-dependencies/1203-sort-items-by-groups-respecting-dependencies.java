import java.util.*;

class Solution{
    private List<Integer> topoSort(List<List<Integer>> graph,int[] indegree,int totalNodes){
        Queue<Integer> queue=new LinkedList<>();
        for(int i=0;i<totalNodes;i++){
            if(indegree[i]==0) queue.offer(i);
        }
        List<Integer> result=new ArrayList<>();
        while(!queue.isEmpty()){
            int node=queue.poll();
            result.add(node);
            for(int neighbor:graph.get(node)){
                indegree[neighbor]--;
                if(indegree[neighbor]==0) queue.offer(neighbor);
            }
        }
        if(result.size()!=totalNodes) return new ArrayList<>();
        return result;
    }

    public int[] sortItems(int n,int m,int[] group,List<List<Integer>> beforeItems){
        int totalGroups=m;
        for(int i=0;i<n;i++){
            if(group[i]==-1) group[i]=totalGroups++;
        }

        List<List<Integer>> itemGraph=new ArrayList<>();
        List<List<Integer>> groupGraph=new ArrayList<>();

        for(int i=0;i<n;i++) itemGraph.add(new ArrayList<>());
        for(int i=0;i<totalGroups;i++) groupGraph.add(new ArrayList<>());

        int[] itemIndegree=new int[n];
        int[] groupIndegree=new int[totalGroups];

        for(int curr=0;curr<n;curr++){
            for(int prev:beforeItems.get(curr)){
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;
                if(group[prev]!=group[curr]){
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        List<Integer> itemOrder=topoSort(itemGraph,itemIndegree,n);
        List<Integer> groupOrder=topoSort(groupGraph,groupIndegree,totalGroups);

        if(itemOrder.isEmpty()||groupOrder.isEmpty()) return new int[0];

        List<List<Integer>> buckets=new ArrayList<>();
        for(int i=0;i<totalGroups;i++) buckets.add(new ArrayList<>());

        for(int item:itemOrder){
            buckets.get(group[item]).add(item);
        }

        int[] answer=new int[n];
        int index=0;

        for(int g:groupOrder){
            for(int item:buckets.get(g)){
                answer[index++]=item;
            }
        }

        return answer;
    }
}