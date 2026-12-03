class Solution {
    public boolean isPalindrome(int x) {
    String s = String.valueOf(x);
    int i = 0;
    int j = s.length()-1;
    boolean res = true;
    while(i<j){
    if(s.charAt(i) != s.charAt(j)){
        res = false;
        break;
       }
       i++;
       j--;
    }
    return res;
    }
}

