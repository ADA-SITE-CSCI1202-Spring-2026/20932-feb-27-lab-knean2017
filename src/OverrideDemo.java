public class OverrideDemo {
    public static void main(String[] args) {

        Teacher teacher1 = new Teacher("Alice", "Smith", "Female", "Computer Science", "CS101, CS102");
        Teacher teacher2 = new Teacher("Alice", "Smith", "Female", "Computer Science", "CS101, CS102");
        Teacher teacher3 = new Teacher("Bob", "Johnson", "Male", "Mathematics", "MATH101, MATH102");
        
        System.out.println(teacher1.toString());
        System.out.println("Teacher 1 equals Teacher 2? - " + teacher1.equals(teacher2));
        System.out.println("Teacher1 equals Teacher 3? - " + teacher1.equals(teacher3));
    }
}

class Person {
    private String firstName;
    private String lastName;
    private String gender;

    
    public Person() {}

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    
    public String getFirstName(){ 
        return firstName; 
    }
    public void setFirstName(String firstName){ 
        this.firstName = firstName; 
    }

    public String getLastName(){ 
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getGender(){
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }

    
    @Override
    public String toString() {
        return "Person [Name: " + firstName + " " + lastName + ", Gender: " + gender + "]";
    }

    
    public boolean equals(Person p) {
        if (p == null) return false;
        return this.firstName.equals(p.firstName) && this.lastName.equals(p.lastName) && this.gender.equals(p.gender);
    }
}


class Teacher extends Person {
    private String department;
    private String courses;

    
    public Teacher() {
        super();
    }

    public Teacher(String firstName, String lastName, String gender, String department, String courses) {
        super(firstName, lastName, gender); 
        this.department = department;
        this.courses = courses;
    }


    public String getDepartment(){ 
        return department; 
    }
    public void setDepartment(String department){
        this.department = department;
    }

    public String getCourses(){ 
        return courses; 
    }
    public void setCourses(String courses){ 
        this.courses = courses; 
    }


    @Override
    public String toString() {
        return super.toString() + " - Teacher [Dept: " + department + ", Courses: " + courses + "]";
    }

    
    public boolean equals(Teacher t) {
        if (t == null) return false;
        return super.equals(t) && this.department.equals(t.department) && this.courses.equals(t.courses);
    }
}