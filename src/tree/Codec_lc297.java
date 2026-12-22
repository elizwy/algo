package tree;

import java.util.Arrays;
import java.util.List;

public class Codec_lc297 {

    public String serialize(TreeNode root) {
        StringBuilder result =new StringBuilder();
        doSerialize(result,root);
        result.deleteCharAt(result.length()-1);
        return result.toString();
    }

    public void doSerialize(StringBuilder result, TreeNode root) {
        if(root == null){
            result.append("None,");
            return;
        }
        result.append(root.val).append(",");
        doSerialize(result,root.left);
        doSerialize(result,root.right);
    }


    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == null){
            return null;
        }
        List<String> split = Arrays.stream(data.split(",")).toList();
        return doDeSerialize(split);
    }

    public TreeNode doDeSerialize(List<String> data){
        if(data.get(0).equals("None")){
            data.remove(0);
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(data.get(0)));
        data.remove(0);
        root.left = doDeSerialize(data);
        root.right = doDeSerialize(data);
        return root;
    }
}
