import java.util.*;

public class mazegen {
    int[][] arr;
    int floor=0;
    int wall=1;
    int exit=2;
    int start=3;
    int startr;
    int startc;
    int exitr;
    int exitc;
    int rows;
    int cols;
    public mazegen(int r, int c){
        rows=r;
        cols=c;
        arr=new int[rows][cols];
    }
    public void putStartandExit(){
        int r=0;
        int c=0;
        while(arr[r][c]!=floor){

            r=(int)(Math.random()*rows);
            c=(int)(Math.random()*cols);
        }
        startr=r;
        startc=c;
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{startr,startc,0});
        boolean[][] visited=new boolean[rows][cols];
        int maxd=0;
        while(!q.isEmpty()){
            int[] curr=q.remove();
            int row=curr[0];
            int col=curr[1];
            int d=curr[2];
            if(row<0 || col<0 || row>arr.length-1 || col>arr[0].length-1) continue;
            if(arr[row][col]==wall) continue;
            if(visited[row][col]){
                continue;
            }
            visited[row][col]=true;
            if(d<maxd){
                continue;
            }
            maxd=d;
            exitr=row;
            exitc=col;
            q.add(new int[]{row-1,col,d+1});
            q.add(new int[]{row+1,col,d+1});
            q.add(new int[]{row,col-1,d+1});
            q.add(new int[]{row,col+1,d+1});
        }
        arr[exitr][exitc]=exit;
        arr[startr][startc]=start;
    }
    public void print(){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
    public int[][] generate(){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j]=0;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i][0]=1;
            arr[i][arr[0].length-1]=1;
        }
        for (int i = 0; i < arr[0].length; i++) {
            arr[0][i]=1;
            arr[arr.length-1][i]=1;
        }
        recur(rows-1,0,0,cols-1);
        putStartandExit();
        return arr;
    }
    public void recur(int top,int   bottom, int left, int right){
        int start_range=bottom+2;
        int end_range=top-1;
        int y=start_range+2*(int)(Math.random()*((end_range-start_range+1)/2));
        for(int i=left+1;i<right;i++){
            arr[y][i]=1;
        }

        start_range=left+2;
        end_range=right-1;
        int x=start_range+2*(int)(Math.random()*((end_range-start_range+1)/2));
        for (int i = bottom+1; i < top; i++) {
            arr[i][x]=1;
        }
        int wall =(int) (Math.random()*5);
        if(wall!=0){
            int gap=left+1+2*(int)(Math.random()*((x-left)/2));
            arr[y][gap]=0;
        }
        if(wall!=1){
            int gap=x+1+2*(int)(Math.random()*((right-x)/2));
            arr[y][gap]=0;
        }
        if(wall!=2){
            int gap=bottom+1+2*(int)(Math.random()*((y-bottom)/2));
            arr[gap][x]=0;
        }
        if(wall!=3){
            int gap=y+1+2*(int)(Math.random()*((top-y)/2));
            arr[gap][x]=0;
        }
        if(top>y+9 && x>left+9){
            recur(top,y,left,x);
        }
        if(top>y+9 && x+9<right){
            recur(top,y,x,right);
        }
        if(bottom+9<y && x+9<right){
            recur(y,bottom,x,right);
        }
        if(bottom+9<y && x>left+9){
            recur(y,bottom,left,x);
        }
    }
    public static void main(String[] args) {
        Scanner f=new Scanner(System.in);
        mazegen a=new mazegen(23,31);
        a.generate();
        a.print();
    }
}