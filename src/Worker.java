public class Worker {
    private String id;
    private String firstName;
    private String lastName;
    private int salary;
    private String specialty;
    private boolean academicEducation;
    private String elementarySchool;
    private String highSchool;

    public Worker() {
    }

    public Worker(String id, String firstName, String lastName, int salary, String specialty,
                  boolean academicEducation, String elementarySchool, String highSchool) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.specialty = specialty;
        this.academicEducation = academicEducation;
        this.elementarySchool = elementarySchool;
        this.highSchool = highSchool;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public boolean isAcademicEducation() { return academicEducation; }
    public void setAcademicEducation(boolean academicEducation) { this.academicEducation = academicEducation; }

    public String getElementarySchool() { return elementarySchool; }
    public void setElementarySchool(String elementarySchool) { this.elementarySchool = elementarySchool; }

    public String getHighSchool() { return highSchool; }
    public void setHighSchool(String highSchool) { this.highSchool = highSchool; }
}
