package bfs;

import datastruct.TreeNode;

import java.util.*;

public class lc111 {
    Queue<TreeNode> queue =new LinkedList<>();
    // 避免回头路，存在环时需要
    Set<TreeNode> visited = new HashSet<>();
    int step=1;
    public int minDepth(TreeNode root) {
        if(root == null){
            return step;
        }
        queue.offer(root);
        while(!queue.isEmpty()){
            // 记录本层节点数
            int size =queue.size();
            for(int i=0; i < size; i++){
                TreeNode current = queue.poll();
                //判断是否终点
                if(current.left() == null && current.right()==null){
                    return step;
                }
                //将子节点全部纳入下一次考虑范围
                queue.offer(current.left());
                queue.offer(current.right());
                visited.add(current);
            }
            step++;
        }

        return step;
    }
}
