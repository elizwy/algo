package tree;

import static java.lang.Math.max;

public class lc124 {


    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    int ans = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        if(root == null) return 0;
        int left = max(0,maxPathSum(root.left));
        int right = max(0,maxPathSum(root.right));
        ans = max(ans,left+right+root.val);
        return max(left,right)+root.val;
    }

}
