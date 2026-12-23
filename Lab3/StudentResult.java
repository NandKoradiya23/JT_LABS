package Lab3;

public class StudentResult {
     double calculateAverage(Student s)
            throws InvalidMarksException {

        double marks[] = s.getMarks();
        double sum = 0;

        for (double m : marks) {

            if (m < 0 || m > 100) {
                throw new InvalidMarksException(
                    "Marks must be between 0 and 100."
                );
            }

            sum += m;
        }

        if (marks.length == 0) {
            throw new InvalidMarksException(
                "Marks array cannot be empty."
            );
        }

        return sum / marks.length;
    }

    
}
