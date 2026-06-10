public class day6 {
    public static void main(String[] args) {
        // int[][] arr=new int[2][3];
        // int [][] arr1=new int[][]{{1,2,3},{4,5,6}};
        // int [][] arr2=new int[2][];
        // int [0]=new int[2];
        // int [1]=new int[3];
        // System.out.println(arr1[0][0]);
        int [][] arr={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
        
    }
}
