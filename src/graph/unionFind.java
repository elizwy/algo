package graph;

import java.util.ArrayList;
import java.util.HashSet;

public class unionFind {


    int[] parent;
    int[] sizes;
    int count;
    public int countBombField(int[][] isChainExplosion) {
        int size = isChainExplosion.length;
        //1. 构建树
        parent = new int[size];
        sizes = new int[size];
        count = size;
        for (int i = 0; i < size; i++) {
            parent[i] = i;
            sizes[i] = 1;
        }

        //2.进行union操作
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (isChainExplosion[i][j] == 1) {
                    union(i, j);
                }
            }
        }


        //3. 获取到根数量
        return count;

    }

    private void union(int i, int j) {
        int firstRoot = find(parent, i);
        int secondRoot = find(parent, j);
        if (firstRoot == secondRoot) {
            return;
        }

        // 小树接入到大树，平滑化
        if (sizes[secondRoot] < sizes[firstRoot]) {
            parent[secondRoot] = firstRoot;
            sizes[firstRoot] += sizes[secondRoot];
        } else {
            parent[firstRoot] = secondRoot;
            sizes[secondRoot] += sizes[firstRoot];
        }
        count--;
    }

    public int find(int[] parent, int x) {
        while (parent[x] != x) {
            // 路径压缩
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }


    public static void main(String[] args) {
        int[][] array = new int[3][4];
        System.out.println(array.length);
        ArrayList list = new ArrayList();
    }
}
