//package tree;
//
//import datastruct.TreeNode;
//
//public class lc99 {
//
//    public void recoverTree(TreeNode root) {
//        TreeNode first=null;
//        TreeNode second =null;
//        TreeNode pre=null;
//
//        inorder(root,pre,first,second);
//
//        int temp =first.val();
//        first.val=second.val();
//        second.val=temp;
//
//    }
//
//    private void inorder(TreeNode root, TreeNode pre,TreeNode first, TreeNode second) {
//
//        if(root ==null){
//            return;
//        }
//        inorder(root.left,pre,first,second);
//
//        if(pre != null && pre.val > root.val){
//            if(first == null){
//                first = pre;
//            }
//            second =root;
//        }
//
//        pre = root;
//        inorder(root.right,pre,first,second);
//
//    }
//}
