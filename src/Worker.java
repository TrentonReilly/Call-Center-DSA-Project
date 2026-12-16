public class Worker extends Person{
    private int workExperience;
    private int callsAnswered;

    public Worker(String name, int age, char gender, int workExperience){
        super(name, age, gender);
        this.workExperience = workExperience;
        callsAnswered = 0;
    }
    public int getWorkExperience(){
        return workExperience;
    }
    public void setWorkExperience(int newExperience){
        workExperience = newExperience;
    }

    public String toString(){
        return("Name: " + super.getName() + ", Age: " + super.getAge() + ", Gender: " + super.getGender() + ", Experience: " + workExperience + ", Calls Answered: " + callsAnswered);
    }
    public int getCallsAnswered(){
        return callsAnswered;
    }
    public void addCallsAnswered(){
        callsAnswered++;
    }
}
