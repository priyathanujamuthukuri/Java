
class Student {
    public String name;
    public int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Average Marks: " + calculateAverage());
    }
}
class prg {
    public static void main(String[] args) {
        int[] marks1 = {85, 90, 78};
        int[] marks2 = {70, 88, 92, 76};
        Student s1 = new Student("priya", marks1);
        Student s2 = new Student("manoja", marks2);
        s1.displayInfo();
        s2.displayInfo();
    }
}