package numberOfStudentsUnableToEatLunch;

import java.util.Deque;
import java.util.LinkedList;

public class NumberOfStudentsUnableToEatLunch {
    public int countStudents(int[] students, int[] sandwiches) {
        int ones = 0;
        int zeroes = 0;
        Deque<Integer> arr = new LinkedList<>();
        for (int i = 0; i < students.length; i++) {
            if (students[i] == 1) {
                ones++;
            } else {
                zeroes++;
            }
            arr.add(students[i]);
        }
        for (int j = 0; j < sandwiches.length; j++) {
            if (sandwiches[j] == 1 && ones == 0 || sandwiches[j] == 0 && zeroes == 0) {
                break;
            }
            while (sandwiches[j] != arr.getFirst()) {
                arr.addLast(arr.getFirst());
                arr.removeFirst();
            }
            arr.removeFirst();
            if (sandwiches[j] == 1) {
                ones--;
            } else {
                zeroes--;
            }
        }
        return arr.size();
    }
}
