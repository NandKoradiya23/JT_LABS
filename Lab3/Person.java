package Lab3;

public class Person {
    private String name;
    private int age;
    
  Person() {
        name = "";
        age = 0;
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Name = " + name + "\nAge = " + age;
    }
}
