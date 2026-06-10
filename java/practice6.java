
public class practice6 {
    public static void main(String[] args) {
        // 1.sum of all elements 2. sum of each row 3. sum of each column
        int [][] a1={
            {0,2,3},
            {4,5,6},
            {7,8,9}
        };
        int totalSum=0;
        for (int i=0;i<a1.length;i++){
            for (int j=0;j<a1[i].length;j++){
                totalSum+=a1[i][j];
            }
        }
        System.out.println("Total Sum: "+totalSum);
        // sum of each row
        for (int i=0;i<a1.length;i++){
            int rowSum=0;
            for (int j=0;j<a1[i].length;j++){
                rowSum+=a1[i][j];
            }
            System.out.println("Sum of row "+i+": "+rowSum);
        }
        // sum of each column
        for (int j=0;j<a1[0].length;j++){
            int colSum=0;
            for (int i=0;i<a1.length;i++){
                colSum+=a1[i][j];
            }
            System.out.println("Sum of column "+j+": "+colSum);
        }

        // 4. find max element 5. find min element
        int max=a1[0][0];
        int min=a1[0][0];
        for (int i=0;i<a1.length;i++){
            for (int j=0;j<a1[i].length;j++){
                if(a1[i][j]>max){
                    max=a1[i][j];
                }
                if(a1[i][j]<min){
                    min=a1[i][j];
                }
            }
        }
        System.out.println("Max element: "+max);
        System.out.println("Min element: "+min);

        // 6. total no. of elements
        int totalElements=0;
        for (int i=0;i<a1.length;i++){
            totalElements+=a1[i].length;
        }
        System.out.println("Total number of elements: "+totalElements);

        // 7. check if matrix is a identity matrix or not
        boolean isIdentity=true;
        for (int i=0;i<a1.length;i++){
            for (int j=0;j<a1[i].length;j++){
                if(i==j && a1[i][j]!=1){
                    isIdentity=false;
                } else if(i!=j && a1[i][j]!=0){
                    isIdentity=false;
                }
            }
        }
        System.out.println("Is identity matrix: "+isIdentity);

        // 8. 8x8 chess board -- W(white) and B(black)
        char [][] chessBoard=new char[8][8];
        for (int i=0;i<chessBoard.length;i++){
            for (int j=0;j<chessBoard[i].length;j++){
                if((i+j)%2==0){
                    chessBoard[i][j]='W';
                } else {
                    chessBoard[i][j]='B';
                }
            }
        }
        for (int i=0;i<chessBoard.length;i++){
            for (int j=0;j<chessBoard[i].length;j++){
                System.out.print(chessBoard[i][j]+" ");
            }
            System.out.println();
        }
        
        // 9. search for an element
        int target=5;
        boolean isFound=false;
        for (int i=0;i<a1.length;i++){
            for (int j=0;j<a1[i].length;j++){
                if(a1[i][j]==target){
                    isFound=true;
                    System.out.println("Element "+target+" found at ("+i+","+j+")");
                }
            }
        }

        // 10.rotate square matrix by 90 degree clockwise
        int n=a1.length;
        //transpose
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int temp=a1[i][j];
                a1[i][j]=a1[j][i];
                a1[j][i]=temp;
            }
        }
        //reverse each row
        for(int i=0;i<n;i++){
            for(int j=0;j<n/2;j++){
                int temp=a1[i][j];
                a1[i][j]=a1[i][n-1-j];
                a1[i][n-1-j]=temp;
            }
        }
        System.out.println("Matrix after 90 degree rotation:");
        for(int i=0;i<a1.length;i++){
            for(int j=0;j<a1[i].length;j++){
                System.out.print(a1[i][j]+" ");
            }
            System.out.println();
        }
        
        // 11.print elements in spiral form
        System.out.println("Spiral order:");
        int top=0,bottom=a1.length-1,left=0,right=a1[0].length-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                System.out.print(a1[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(a1[i][right]+" ");
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(a1[bottom][i]+" ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(a1[i][left]+" ");
                }
                left++;
            }
        }
        System.out.println();
        
        // 12.if element is 0 - set entire row and column to 0
        int rows=a1.length;
        int cols=a1[0].length;
        boolean[] rowZero=new boolean[rows];
        boolean[] colZero=new boolean[cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(a1[i][j]==0){
                    rowZero[i]=true;
                    colZero[j]=true;
                }
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(rowZero[i] || colZero[j]){
                    a1[i][j]=0;
                }
            }
        }
        System.out.println("Matrix after setting rows and columns to 0:");
        for(int i=0;i<a1.length;i++){
            for(int j=0;j<a1[i].length;j++){
                System.out.print(a1[i][j]+" ");
            }
            System.out.println();
        }
    }
}