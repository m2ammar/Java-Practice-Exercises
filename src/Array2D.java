public class Array2D {
    public static void main(String[] args){
        int sum=0;
        //Define 2D array
        int[][] matrix={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        //printing 2D array
        //Advance way to do
//        System.out.println("2D array");
//        for(int[] row: matrix){
//            for(int col: row ){
//                System.out.print(col +" ");
//            }
//            System.out.println();
//        }
        //Easy way to do
        for(int i=0; i< matrix.length; i++){//row
            for(int j=0; j<matrix[i].length; j++){//column
                sum +=matrix[i][j];
                System.out.print(matrix[i][j]+" ");
            }System.out.println();
        }System.out.println(sum);
    }
}
