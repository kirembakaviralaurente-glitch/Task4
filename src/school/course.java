package school;

import java.util.List;
import java.util.ArrayList;

public class course {
    int courseId;
    String courseName;
    List<university> univ;

    public course(int courseId, String courseName) {
        if (courseName.length() < 2) {
            System.out.println("Course name too short!");
        }
        this.courseId = courseId;
        this.courseName = courseName;
        univ = new ArrayList<>();
    }

    public void adduniversity(university univadd) {
        univ.add(univadd);
    }

    public void displayuniversityinformation() {
        System.out.println("Course Id: " + courseId);
        System.out.println("Course Name: " + courseName);
        for (university a : univ) {
            a.ShowuniversityInformation();
        }
    }
}
