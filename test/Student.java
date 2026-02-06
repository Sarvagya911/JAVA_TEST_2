package test;

class Student {

    String name;
    int marksObtained;

    static String collegeName = "LPU";
    static final int MAX_MARKS = 100;

    Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }

    void display() {
        double percentage = (marksObtained * 100.0) / MAX_MARKS;

        System.out.println("Name: " + name);
        System.out.println("College Name: " + collegeName);
        System.out.println("Marks Obtained: " + marksObtained);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println();
    }

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 80);
        Student s2 = new Student("Anita", 90);

        s1.display();
        s2.display();
    }
}
