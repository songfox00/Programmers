    class Solution {
        public int[] solution(String[] keyinput, int[] board) {
            int[] answer = {0,0};
            
            for(int i=0;i<keyinput.length;i++){
                String dir=keyinput[i];
                
                if(dir.equals("left") && answer[0]-1>=-board[0]/2){
                    answer[0]-=1;
                }
                else if(dir.equals("right") && answer[0]+1<=board[0]/2){
                    answer[0]+=1;
                }
                else if(dir.equals("up") && answer[1]+1<=board[1]/2){
                    answer[1]+=1;
                }
                else if(dir.equals("down") && answer[1]-1>=-board[1]/2){
                    answer[1]-=1;    
                }
            }
            
            return answer;
        }
    }