class Student extends Person {

    private String course;

    public Student(String name, String course) {
        super(name);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String displayInfo() {
        return "Student Name: " + getName() +
               "\nCourse: " + course;
    }
}