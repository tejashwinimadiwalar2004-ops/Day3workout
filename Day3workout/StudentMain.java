// Parent class
class Student {
    private String name;
    private int marks;

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getter
    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    // Setter
    public void setMarks(int marks) {
        if (marks >= 0)
            this.marks = marks;
    }

    // Method to calculate grade
    String calculateGrade() {
        if (marks >= 75)
            return "A";
        else if (marks >= 50)
            return "B";
        else
            return "C";
    }
}

// Subclass
class GraduateStudent extends Student {
    int bonusMarks;

    GraduateStudent(String name, int marks, int bonusMarks) {
        super(name, marks);
        this.bonusMarks = bonusMarks;
    }

    @Override
    String calculateGrade() {
        int total = getMarks() + bonusMarks;

        if (total >= 80)
            return "A+";
        else if (total >= 60)
            return "A";
        else
            return "B";
    }
}

// Main class
class StudentMain {
    public static void main(String[] args) {

        Student s1 = new Student("Teja", 70);
        GraduateStudent s2 = new GraduateStudent("Ravi", 70, 10);

        System.out.println(s1.getName() + " Grade: " + s1.calculateGrade());
        System.out.println(s2.getName() + " Grade: " + s2.calculateGrade());
    }
}
