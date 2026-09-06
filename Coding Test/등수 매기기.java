class Solution {
    public int[] solution(int[][] score) {
        int[] answer = new int[score.length];
        int avgList[] = new int[score.length];
        
        for(int i=0;i<score.length;i++){
            avgList[i]=(score[i][0]+score[i][1]);
        }
        
        for(int i=0;i<avgList.length;i++){
            int cnt=1;
            for(int j=0;j<avgList.length;j++){
                if(i==j)
                    continue;
                
                if(avgList[i]<avgList[j]){
                    cnt++;
                }
            }
                answer[i]=cnt;
        }
        return answer;
    }
}