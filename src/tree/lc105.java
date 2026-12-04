package tree;

import datastruct.TreeNode;

import java.util.HashMap;

public class lc105 {
    HashMap<Integer,Integer> hashMap =new HashMap();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // 索引化
        int index=0;
        for(int data:inorder){
            hashMap.put(data,index++);
        }

        return doBuild(preorder,0,inorder.length,0,inorder.length);
    }

    private TreeNode doBuild(int[] preorder, int preLeft, int preRight,int inLeft,int inRight) {
        if(preLeft > preRight){
            return null;
        }
        int rootData = preorder[preLeft];
        int inOrderRootIndex = hashMap.get(rootData);
        int numLeft = inOrderRootIndex-inLeft;

        TreeNode root = new TreeNode(rootData);
        root.left = doBuild(preorder,preLeft+1,preLeft+numLeft,inLeft,inOrderRootIndex-1);
        root.right= doBuild(preorder,preLeft+numLeft+1,preRight,inOrderRootIndex+1,inRight);

        return root;
    }
}
