
public class AcademicRecord {

    private double[] marks;

    public AcademicRecord(double[] marks) {
        this.marks = marks;
    }

    public double calculateTotal() {
        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total;
    }

    public double calculatePercentage() {
        return calculateTotal() / marks.length;
    }

    public String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "Needs Improvement";
    }

    public double[] getMarks() {
        return marks;
    }
}
