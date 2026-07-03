class Lecturer extends Person {

    private String department;

    public Lecturer(String name, String department) {
        super(name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String displayInfo() {
        return "Lecturer Name: " + getName() +
               "\nDepartment: " + department;
    }
}