class Solution {
    public String reverseWords(String s) {
        String[] strArr = s.split("\\s+");
        
        int left = 0;
        int right = strArr.length - 1;
        
        while(left < right){
            String temp = strArr[left];
            strArr[left] = strArr[right];
            strArr[right] = temp;
            left++;
            right--;
        }
        String reverse = String.join(" ", strArr);
    
    return reverse.strip();
    }
}