class Solution {
    int dx[] = {-1,0,1,0} ;
    int dy[] = {0,1,0,-1} ;
    int[] smallest(){
        return new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE} ;
    }
    int[] largest(){
        return new int[]{-1,-1} ;
    }
    void dfs(int land[][],int i,int j,int small[],int large[]){
        if(i < 0 || j < 0 || i >= land.length || j >= land[0].length || land[i][j] == 0) return ;
        land[i][j] = 0 ;
        small[0] = Math.min(i,small[0]) ;
        small[1] = Math.min(j,small[1]) ;
        large[0] = Math.max(i,large[0]) ;
        large[1] = Math.max(j,large[1]) ;

        for(int move = 0 ; move < 4 ; move++){
            dfs(land,i + dx[move], j + dy[move],small,large) ;
        }
    }
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> res = new ArrayList<>() ;
        for(int i = 0 ; i < land.length ; i++){
            for(int j = 0 ; j < land[0].length ; j++){
                if(land[i][j] == 1){
                    int small[] = smallest() ;
                    int large[] = largest() ;
                    dfs(land,i,j,small,large) ;
                    res.add(new int[]{small[0],small[1],large[0],large[1]}) ;
                }
            }
        }

        int[][] last = new int[res.size()][4] ;
        for(int i = 0 ; i < res.size() ; i++){
            last[i] = res.get(i) ;
        }
        return last ;
    }
}