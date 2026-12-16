/**
 * This class holds the traits that make up a worker.
 * This includes work experience and how many calls they've answered.
 * This class inherits from the person class.
 */

public class Worker extends Person{
    private int workExperience;
    private int callsAnswered;


    /**
     * This method constructs the needed template for a worker.
     * @param name
     * @param age
     * @param gender
     * @param workExperience
     */
    public Worker(String name, int age, char gender, int workExperience){
        super(name, age, gender);
        this.workExperience = workExperience;
        callsAnswered = 0;
    }

    /**
     * Returns the integer of years of work experience the worker has.
     * @return workExperience
     */
    public int getWorkExperience(){
        return workExperience;
    }

    /**
     * Sets the amonut of years of work experience the worker has. newExperience equals to workExperience.
     * This method does not return anythings.
     * @param newExperience
     */
    public void setWorkExperience(int newExperience){
        workExperience = newExperience;
    }

    /**
     * This gets all of the variables that make up a person and puts them in a string.
     * @return the following string
     */
    public String toString(){
        return("Name: " + super.getName() + ", Age: " + super.getAge() + ", Gender: " + super.getGender() + ", Experience: " + workExperience + ", Calls Answered: " + callsAnswered);
    }

    /**
     * This returns the integer of years the worker has in experience.
     * @return callsAnswered
     */
    public int getCallsAnswered(){
        return callsAnswered;
    }

    /**
     * When a call is answered, callsAnswered wlil be added for the worker.
     * Nothing is returned.
     */
    public void addCallsAnswered(){
        callsAnswered++;
    }
}
