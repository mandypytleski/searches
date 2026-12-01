import java.util.ArrayDeque;
import java.util.Queue;

public class PathSumBFS {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    private static class State {
        final TreeNode node;
        final int remainingSum;

        State(TreeNode node, int remainingSum) {
            this.node = node;
            this.remainingSum = remainingSum;
        }
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }

        Queue<State> queue = new ArrayDeque<>();
        queue.add(new State(root, targetSum));

        while (!queue.isEmpty()) {
            State state = queue.remove();
            TreeNode node = state.node;

            if (node.left == null && node.right == null && node.val == state.remainingSum) {
                return true;
            }
            if (node.left != null) {
                queue.add(new State(node.left, state.remainingSum - node.val));
            }
            if (node.right != null) {
                queue.add(new State(node.right, state.remainingSum - node.val));
            }
        }

        return false;
    }
}
