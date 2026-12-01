import java.util.ArrayDeque;
import java.util.Deque;

public class PathSumDFS {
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

        Deque<State> stack = new ArrayDeque<>();
        stack.push(new State(root, targetSum));

        while (!stack.isEmpty()) {
            State state = stack.pop();
            TreeNode node = state.node;

            if (node.left == null && node.right == null && node.val == state.remainingSum) {
                return true;
            }
            if (node.right != null) {
                stack.push(new State(node.right, state.remainingSum - node.val));
            }
            if (node.left != null) {
                stack.push(new State(node.left, state.remainingSum - node.val));
            }
        }

        return false;
    }
}
