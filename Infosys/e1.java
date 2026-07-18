import java.io.*;
public class e1{
    public static long conversion(int q,int[][] queries, int[] A){
        long sum=0;
        for(int i=0;i<q;i++){
            if(queries[i][0]==1){
                int l=queries[i][1];
                int r=queries[i][2];
                int val=A[l];

                for(int k=l;k<=r;k++){
                    A[k]=(k-l+1)*val;
                }
            }
            if(queries[i][0]==2){
                int l=queries[i][1];
                int r=queries[i][2];

                for(int k=l;k<=r;k++){
                    sum+=A[k];
                }
            }
        }
        return sum%1000000007;

    }
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] A=new int[n];
        for(int i=0;i<n;i++){
            A[i]=Integer.parseInt(br.readLine());
        }
        int q=Integer.parseInt(br.readLine());
        int[][] queries=new int[q][3];
        for(int i=0;i<q;i++){
            String[] parts=br.readLine().split(" ");
            for(int j=0;j<3;j++){
                queries[i][j]=Integer.parseInt(parts[j]);
            }
        }
        System.out.println(conversion(q, queries, A));

    }
}