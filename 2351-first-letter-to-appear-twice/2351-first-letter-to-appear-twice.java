class Solution {
    public char repeatedCharacter(String s) {
        int[] frequency = new int[26];
        for(char ch:s.toCharArray())
        {
            frequency[ch-'a']++;
            if(frequency[ch-'a']>=2)return ch;
        }



        return 'z';
        
    }
}