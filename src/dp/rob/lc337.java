package dp.rob;

import datastruct.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class lc337 {

    Map<TreeNode,Integer> memory =new HashMap<>();

    public int rob(TreeNode root) {
        if(root == null){
            return 0;
        }

        if(memory.containsKey(root)){
            return memory.get(root);
        }
        int do_id = root.val()
                + (root.left() == null ? 0 : rob(root.left().left()) + rob(root.left().right()))
                + (root.right() == null ? 0: rob(root.right().left())+ rob((root.right().left())));

        int not_do = (root.left() == null ? 0 : rob(root.left()) )
                + (root.right() == null ? 0: rob(root.right()));

        int res = Math.max(do_id,not_do);
        memory.put(root,res);
        return res;

    }


}
