import school.university;
import school.course;

public class Main {
    public static void main(String[] args) {
        university a1 =new university("iuea","kansanga","iuea@gmail.com",256777777);
        university a2 =new university("KIU","kansanga","KIU@gmail.com",256888887);
        course b = new course(322,"BIT");

        b.adduniversity(a2);
        b.displayuniversityinformation();

        a1.ShowuniversityInformation();
        }
    }
