import java.util.*;

class Main {    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int m =  sc.nextInt();      
        sc.nextLine();
        
        int[][] map = new int[n][m];
        boolean[][] visited = new boolean[n][m];
        int[] dx = {0,0,1,-1};
        int[] dy = {-1,1,0,0};
        int result = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            String s = sc.nextLine();
            for(int j=0; j<m; j++){
                map[i][j] = s.charAt(j) - '0';
            }
        }
        
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0, 1});
        visited[0][0] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            for(int i=0; i<4; i++){
                int r = cur[0] + dx[i];
                int c = cur[1] + dy[i];
                if(r>=n||c>=m||r<0||c<0) continue;
                if(visited[r][c]||map[r][c]!=1) continue;

                if(r==n-1 && c==m-1
                   && result > cur[2]+1) 
                    result = cur[2]+1;
                visited[r][c] = true;
                q.offer(new int[]{r,c,cur[2]+1});
            }
        }

        System.out.print(result);
    }
}