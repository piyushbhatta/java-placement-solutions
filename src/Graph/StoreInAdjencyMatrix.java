package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class StoreInAdjencyMatrix {
    public static void main(String[] args) {
        // Base 1 Graph
        int n=5;
        int[][] mat = new int[n+1][n+1];
        // Bidirectional Cyclic Graph
        //1---2
        mat[1][2]=1;
        mat[2][1]=1;

        //3---1
        mat[3][1]=1;
        mat[1][3]=1;

        //3---4
        mat[3][4]=1;
        mat[4][3]=1;

        //4---5
        mat[4][5]=1;
        mat[5][4]=1;

        //5---2
        mat[2][5]=1;
        mat[5][2]=1;

        for(int i=0;i< mat.length;i++){
            for(int j=0;j< mat[0].length;j++){
                if(mat[i][j]==1){
                    System.out.println(i+" "+j);
                }
            }
        }

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            list.add(new ArrayList<>());
        }
        list.get(1).add(2);
        list.get(2).add(1);

        list.get(3).add(1);
        list.get(1).add(3);

        list.get(3).add(4);
        list.get(4).add(3);

        list.get(4).add(5);
        list.get(5).add(4);

        list.get(5).add(2);
        list.get(2).add(5);

        for (int i = 1; i <= n; i++) {
            System.out.println(i + " -> " + list.get(i));
        }
    }
}
