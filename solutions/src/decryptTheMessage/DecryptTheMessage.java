package decryptTheMessage;

public class DecryptTheMessage {
    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder();
        String[] tokens = s.split(" ");
        for (int i = 0; i < tokens.length; i++) {
            String tok = tokens[i];
            StringBuilder t = new StringBuilder();
            int num = 0;
            for (int j = 0; j < tok.length(); j++) {
                if (tok.charAt(j) == '#') {
                    num = Integer.parseInt(tok.substring(j + 1));
                    break;
                } else {
                    t.append(tok.charAt(j));
                }
            }
            for (int j = 0; j < t.length(); j++) {
                int a = Math.floorMod(t.charAt(j) - 'a' - num, 26);
                t.setCharAt(j, (char) (a + 'a'));
            }
            sb.append(t);
            if (i != tokens.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
