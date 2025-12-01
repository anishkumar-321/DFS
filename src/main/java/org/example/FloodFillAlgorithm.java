package org.example;

public class FloodFillAlgorithm {

    public static void dfs(int mat[][], int initialColor,int newColor,int rowNumber,int colNumber,int rowSize,int colSize) {
        mat[rowNumber][colNumber]=newColor;
        int delRow[] = new int[]{-1,0,+1,0};
        int delCol[]= new int[]{0,+1,0,-1};
        for(int i=0;i<4;i++){
            int newRow = rowNumber+delRow[i];
            int newCol = colNumber+delCol[i];
            if(newRow>=0 && newRow<rowSize && newCol>=0 && newCol<colSize && mat[newRow][newCol]==initialColor){
                dfs(mat,initialColor,newColor,newRow,newCol,rowSize,colSize);
            }
        }
    }

    public static int[][] findFloodFillAlgorithm(int image[][],int sr,int sc,int newColor){
        int initialColor = image[sr][sc];
        if (initialColor != newColor) {
            dfs(image, initialColor, newColor, sr, sc, image.length, image[0].length);
           return image;
        }
        return image;
    }

    public static void main(String[] args) {
        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };
        int sr = 1;
        int sc = 1;
        int newColor = 2;

      int[][] result= findFloodFillAlgorithm(image,sr,sc,newColor);
          for(int i=0;i<image.length;i++){
              for(int j=0;j<image[0].length;j++){
                  System.out.print(result[i][j]+" ");
              }
              System.out.println();
          }
    }
}
