import java.util.List;

public class StudentManagement {

    public record StudentRecord(String studentName, int registerNumber, int marks) {
    }

    private static final List<StudentRecord> SAMPLE_STUDENTS = List.of(
        new StudentRecord("Arun", 101, 75),
        new StudentRecord("Asha", 102, 42),
        new StudentRecord("Ravi", 103, 50)
    );

    public static String getStudentResult(int marks) {
        if (marks >= 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static String formatStudentRecords(List<StudentRecord> students) {
        String newline = System.lineSeparator();
        StringBuilder output = new StringBuilder("STUDENT MANAGEMENT RECORDS")
            .append(newline)
            .append("Student Name | Register Number | Marks | Result")
            .append(newline);

        for (StudentRecord student : students) {
            output.append(student.studentName())
                .append(" | ").append(student.registerNumber())
                .append(" | ").append(student.marks())
                .append(" | ").append(getStudentResult(student.marks()))
                .append(newline);
        }
        return output.toString();
    }

    public static void main(String[] args) {
        System.out.print(formatStudentRecords(SAMPLE_STUDENTS));
    }
}
