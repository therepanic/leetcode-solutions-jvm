package sumOfDigitsInBaseK;

public class SumOfDigitsInBaseK {
    public int sumBase(int n, int k) {
        int a = 0;
        String s = Integer.toString(n, k);
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                a += s.charAt(i) - '0';
            }
        }
        return a;
    }
}
