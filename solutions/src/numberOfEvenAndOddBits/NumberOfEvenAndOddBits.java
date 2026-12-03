package numberOfEvenAndOddBits;

public class NumberOfEvenAndOddBits {
    public int[] evenOddBit(int n) {
        String a = Integer.toBinaryString(n);
        int even = 0;
        int odd = 0;
        for (int i = a.length() - 1; i >= 0; i--) {
            if (a.charAt(i) == '1') {
                if ((a.length() - i - 1) % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
        }
        return new int[] {even, odd};
    }
}
