 import java.util.Scanner;
 public class multi{

    public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
          int r1=sc.nextInt();
          int c1=sc.nextInt();
          int r2=sc.nextInt();
          int c2=sc.nextInt();
          
          int[][] arr=new int[r1][c1];
          int[][] arr2=new int[r2][c2];
          int[][] res=new int[r1][c2];
          if(r2!=c1){
            System.out.print("invalid matrix");
          }
          for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j]=sc.nextInt();
            }
          }
          for(int i=0;i<r2;i++){
            for(int k=0;k<c2;k++){
                arr2[i][k]=sc.nextInt();
            }


          }
          for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
              for(int k=0;k<c1;k++)
                res[i][j]+=arr[i][k]*arr2[k][j];
            }

          }
          for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
 }
   