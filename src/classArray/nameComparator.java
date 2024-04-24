package classArray;

public class NameComparator {
    public static void insertionSort(Student[] students) {
        int n = students.length;
        for (int i = 1; i < n; ++i) {
            Student key = students[i];
            int j = i - 1;

            /* Move elements of students[0..i-1], that are
               greater than key, to one position ahead
               of their current position */
            while (j >= 0 && students[j].getName().compareTo(key.getName()) > 0) {
                students[j + 1] = students[j];
                j = j - 1;
            }
            students[j + 1] = key;
        }
    }
}
