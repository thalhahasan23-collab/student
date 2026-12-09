import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StudentManagementTest {

    @Test
    public void testPassResult() {
        assertEquals("PASS",
            StudentManagement.getStudentResult(75));
    }

    @Test
    public void testFailResult() {
        assertEquals("FAIL",
            StudentManagement.getStudentResult(35));
    }

    @Test
    public void testMinimumPassMark() {
        assertEquals("PASS",
            StudentManagement.getStudentResult(50));
    }

    @Test
    public void testDisplaysEachStudentRecordWithResult() {
        List<StudentManagement.StudentRecord> students = List.of(
            new StudentManagement.StudentRecord("Arun", 101, 75),
            new StudentManagement.StudentRecord("Asha", 102, 42)
        );

        String output = StudentManagement.formatStudentRecords(students);

        assertTrue(output.contains("Arun | 101 | 75 | PASS"));
        assertTrue(output.contains("Asha | 102 | 42 | FAIL"));
    }
}
