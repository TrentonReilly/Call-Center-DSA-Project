public class Worker extends Person{
    private int workExperience;

    public Worker(String name, int age, char gender, int workExperience){
        super(name, age, gender);
        this.workExperience = workExperience;
    }
    public int getWorkExperience(){
        return workExperience;
    }
    public void setWorkExperience(int newExperience){
        workExperience = newExperience;
    }

    public String toString(){
        return("Name: " + super.getName() + ", Age: " + super.getAge() + ", Gender: " + super.getGender() + ", Experience: " + workExperience);
    }
}
