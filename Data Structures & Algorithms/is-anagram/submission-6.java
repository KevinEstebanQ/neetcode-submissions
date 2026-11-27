class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int[] freqList = new int[26];
        for(Character c: s.toCharArray()){
            freqList[(int)c - 'a']++;
        }
               
        int[] freqListB = new int[26];
        for(Character c: t.toCharArray()){
            freqListB[(int)c - 'a']++;
        }

        return Arrays.equals(freqList, freqListB);
    }
}
