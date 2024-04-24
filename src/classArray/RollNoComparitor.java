package classArray;

public class RollNoComparitor {
    public static void bubbleSort(Student[] students) {
        int n = students.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (students[j].getRollno() > students[j+1].getRollno()) {
                    // Swap students[j] with students[j+1]
                    Student temp = students[j];
                    students[j] = students[j+1];
                    students[j+1] = temp;
                }
            }
        }
    }
}
