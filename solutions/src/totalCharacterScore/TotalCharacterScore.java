package totalCharacterScore;

public class TotalCharacterScore {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] ch = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            ch[chars.charAt(i) - 'a'] = limits[i];
        }
        int s = 0;
        for (int i =  0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (ch[c - 'a'] > 0) {
                s++;
                ch[c - 'a']--;
            }
        }
        return s;
    }
}
