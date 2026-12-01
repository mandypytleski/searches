public class Main {
    public static void main(String[] args) {
        PathSumDFS.TreeNode dfsTree = new PathSumDFS.TreeNode(1);
        dfsTree.left = new PathSumDFS.TreeNode(2);
        System.out.println("Path Sum DFS: "
                + new PathSumDFS().hasPathSum(dfsTree, 3));

        PathSumBFS.TreeNode bfsTree = new PathSumBFS.TreeNode(1);
        bfsTree.left = new PathSumBFS.TreeNode(2);
        System.out.println("Path Sum BFS: "
                + new PathSumBFS().hasPathSum(bfsTree, 3));

        CloneGraphDFS.Node dfsFirst = new CloneGraphDFS.Node(1);
        CloneGraphDFS.Node dfsSecond = new CloneGraphDFS.Node(2);
        dfsFirst.neighbors.add(dfsSecond);
        dfsSecond.neighbors.add(dfsFirst);
        CloneGraphDFS.Node dfsCopy = new CloneGraphDFS().cloneGraph(dfsFirst);
        System.out.println("Clone Graph DFS: "
                + dfsCopy.val + " -> " + dfsCopy.neighbors.get(0).val);

        CloneGraphBFS.Node bfsFirst = new CloneGraphBFS.Node(1);
        CloneGraphBFS.Node bfsSecond = new CloneGraphBFS.Node(2);
        bfsFirst.neighbors.add(bfsSecond);
        bfsSecond.neighbors.add(bfsFirst);
        CloneGraphBFS.Node bfsCopy = new CloneGraphBFS().cloneGraph(bfsFirst);
        System.out.println("Clone Graph BFS: "
                + bfsCopy.val + " -> " + bfsCopy.neighbors.get(0).val);
    }
}
