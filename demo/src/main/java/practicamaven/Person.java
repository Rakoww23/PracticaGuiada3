package practicamaven;

public class Person {
    private String name;
    private int age;
    private boolean isStudent;

    public Person(){
       
    }
    
    public Person(String name, int age, boolean isStudent){
        this.name = name;
        this.age = age;
        this.isStudent = isStudent;
    }
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
    public boolean isStudent(){
        return isStudent;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setStudent(boolean isStudent) {
        this.isStudent = isStudent;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
    public String toString() {
        return " name: " + name + " age : " + age + " is student? " + isStudent;
    }
}

