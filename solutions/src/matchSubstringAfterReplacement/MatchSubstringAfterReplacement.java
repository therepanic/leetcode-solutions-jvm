package matchSubstringAfterReplacement;

public class MatchSubstringAfterReplacement {
    public boolean matchReplacement(String s, String SUB, char[][] mappings) {
        boolean[][] cache = new boolean[123][123];
        char[] ch = s.toCharArray();
        char[] sub = SUB.toCharArray();
        for (int i = 0; i < mappings.length; i++) {
            cache[mappings[i][0]][mappings[i][1]] = true;
        }
        for (int i = 0; i <= s.length() - sub.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = i; j < i + sub.length; j++) {
                sb.append(ch[j]);
            }
            boolean nah = true;
            for (int j = 0; j < sb.length(); j++) {
                if (sb.charAt(j) != sub[j] && !cache[sub[j]][sb.charAt(j)]) {
                    nah = false;
                    break;
                }
            }
            if (nah) {
                return true;
            }
        }
        return false;
    }
}
