package lt.vcd;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    static void main() {
        Student[] students = {new Student("Marta", 82), new Student( "Jonas", 95),
                new Student("Ieva", 71), new Student("Tomas", 88)};



        Arrays.sort(students, ((o1, o2) -> ((String) (o1.getName())).compareTo(o2.getName())));
        System.out.print("By name: " + Arrays.toString(students));

        System.out.println();

        Arrays.sort(students, ((o1, o2) -> {
            if(o1.getGrade() > o2.getGrade()) {
                return -1;
            }
            if (o1.getGrade() < o2.getGrade()) {
                return 1;
            }
            return 0;
        }));

        System.out.print("By grade: " + Arrays.toString(students));

    }
}
