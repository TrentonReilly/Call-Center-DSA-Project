public class Person{
    private String name;
    private int age;
    private char gender;
    private int workExperience;

    public Person(String name, int age, char gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name = newName;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int newAge){
        this.age = newAge;
    }

    public char getGender(){
        return this.gender;
    }
    public void setGender(char gen){
        this.gender = gen;
    }
}