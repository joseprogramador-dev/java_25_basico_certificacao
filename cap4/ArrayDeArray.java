public class ArrayDeArray {
    void main() {
      int [][] a= new int[2][2];
      int [][] b= new int[][]{{1,2,3},{0},{3,4}};
      int [][] c= {{1,2},{0,3}};
      int  d[][]= new int[2][];
      int f[][][]= new int[][][]{
        {
          {1,2},{3,4}
        },{
          {5,6},{7,8}
        }
      };
      
      //IO.println(d[0][0]);
      //e= new int[2][2];
      
      a[0][0]=5;
      a[1][1]=7; 
      
      d[0]= new int[]{3,4,5};
      d[1]= new int[6];
      
      
      mostrarMatriz(a);
      mostrarMatrizForEach(a);
      mostrarMatriz(b);
      mostrarMatriz(c);
      mostrarMatriz(d);
      mostrarMatriz(f);
      mostrarMatrizForEach(f);
    }
    void mostrarMatriz(int[][][] a){
      IO.println("--------");
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
          for(int k=0;k<a[i][j].length;k++){
            IO.print(a[i][j][k]+" ");
          }
          IO.println();
        }
        IO.println();
      }    
    }
    void mostrarMatriz(int[][] a){
      IO.println("--------");
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
          IO.print(a[i][j]+" ");
        }
        IO.println();
      }    
    }
    void mostrarMatrizForEach(int[][][] a){
      IO.println("--------");
      for(int[][] i:a){
        for(int j[]:i){
          for(int k:j){
            IO.print(k+" ");
          }
          IO.println();
        }
        IO.println();
      }
    }
    void mostrarMatrizForEach(int[][] a){
      IO.println("--------");
      for(int[] i:a){
        for(int j:i){
          IO.print(j+" ");
        }
        IO.println();
      }
    }
}

