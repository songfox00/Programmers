class Solution {
    public int solution(String A, String B) {
        int answer = -1;
        int len=A.length();
        String nxtStr=A;
        
        for(int i=0;i<len;i++){
            if(nxtStr.equals(B)){
                answer=i;
                break;
            }
            
            nxtStr = nxtStr.charAt(len-1)+nxtStr.substring(0, len-1);
        }
        
        return answer;
    }
}