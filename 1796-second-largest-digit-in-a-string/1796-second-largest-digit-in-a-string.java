class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondlargest= -1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)-'0'>=0 && s.charAt(i)-'0'<=9){
                if(s.charAt(i)-'0'>largest){
                    secondlargest=largest;
                    largest=s.charAt(i)-'0';
                    
                }
                else if(s.charAt(i)-'0'>secondlargest &&
                s.charAt(i)-'0'<largest){
                    secondlargest=s.charAt(i)-'0';
                }
            }
        }
        return secondlargest;
    }
}