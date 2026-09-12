class Solution {
    public int solution(String my_string) {
        int answer = 0;
        String straight="";
        
        for(int i=0;i<my_string.length();i++){
            char c=my_string.charAt(i);
            
            if (c >= '0' && c <= '9'){
                straight+=c;
            }
            else if(!straight.isEmpty()){
                answer+=Integer.parseInt(straight);
                straight="";
            }
        }
        
        if(!straight.isEmpty())
            answer+=Integer.parseInt(straight);
        
        
        return answer;
    }
}