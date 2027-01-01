class Solution {
    public char solution(String s) {
        int[] count = new int[26];

        for (int i=0; i<s.length(); i++) {
            char c = s.charAt(i);

            count[c - 'a']++;
        }

        int max = 0;
        int idx = 0;
        for (int j=0; j<count.length; j++) {
            if (count[j] > max) {
                max = count[j];
                idx = j;
            }
        }

        return (char) (idx + 'a');
    }
}
