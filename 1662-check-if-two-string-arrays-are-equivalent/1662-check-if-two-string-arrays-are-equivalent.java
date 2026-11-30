class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder Str1 = new StringBuilder();
        StringBuilder Str2 = new StringBuilder();
        for(int i=0;i<word1.length;i++){
            Str1.append(word1[i]);
        }
        for(int i=0;i<word2.length;i++){
            Str2.append(word2[i]);
        }
        return Str1.toString().equals(Str2.toString());
    }
}