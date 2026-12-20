package tree;

public class DiameterOfBinaryTree_lc543 {
    int maxDiameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
       maxDiamater(root);
       return maxDiameter;
    }

    private int maxDiamater(TreeNode root) {
        if(root == null){
            return 0;
        }
        int left = maxDiamater(root.left);
        int right =maxDiamater(root.right);
        int diameter = left + right;
        maxDiameter = Math.max(maxDiameter,diameter);
        return 1 + Math.max(left,right);
    }

}
