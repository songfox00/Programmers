class Solution {
    public String solution(String letter) {
        String answer = "";
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };
        
        String[] words=letter.split(" ");
        
        for(String w : words){
            for(int i=0;i<morse.length;i++){
                if(w.equals(morse[i])){
                    answer+=(char)(i + 97);
                }
            }
        }
        
        return answer;
    }
}