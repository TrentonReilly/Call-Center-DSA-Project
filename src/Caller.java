import java.util.LinkedList;
import java.util.Queue;


/**
 * This class is responsible for holding the methods that make up a person.
 * This class inherits from the person class and implements the contactable interface.
 *
 */
public class Caller extends Person implements Contactable{

    private String phoneNumber;
    private String homeAddress;
    private String issue;
    private Queue<Call> callList;


    /**
     * This constructs a person with a name, age, gender, home address, phone number, and issue.
     * @param name
     * @param age
     * @param gender
     * @param homeAddress
     * @param phoneNumber
     * @param issue
     */
    public Caller(String name, int age, char gender, String homeAddress, String phoneNumber, String issue){
        super (name, age, gender);
        this.homeAddress = homeAddress;
        this.phoneNumber = phoneNumber;
        this.issue = issue;
        callList = new LinkedList<Call>();

    }

    /**
     * Returns the phone number of the person
     * @return phoneNumber
     */

    public String getPhoneNumber(){
        return phoneNumber;
    }

    /**
     * Sets the phone number of the person. newNumber matches the value of phoneNumber
     * Nothing is returned.
     * @param newNumber
     */
    public void setPhoneNumber(String newNumber) {
        this.phoneNumber = newNumber;
    }

    /**
     * Returns the home address of the person.
     * @return homeAddress
     */
    public String getHomeAddress(){
        return homeAddress;
    }

    /**
     * Sets the home address of the person. newAddress matches the homeAddress.
     * @param newAddress
     */
    public void setHomeAddress(String newAddress){
        this.homeAddress = newAddress;
    }

    /**
     * Returns the issue of the person.
     * @return issue
     */
    public String getIssue(){
        return issue;
    }

    /**
     * Set the issue of the person. newIssue matches issue.
     * Nothing is returned.
     * @param newIssue
     */
    public void setIssue(String newIssue){
        this.issue = newIssue;
    }

    /**
     * Sends a call to the receiver.
     * Nothing is returned
     * @param receiver
     * @param issueDiffuculty
     */
    public void makeCall(Contactable receiver, int issueDiffuculty){
        receiver.receiveCall(new Call(receiver, this, issueDiffuculty));
    }

    /**
     * Adds a call to the callList linked list.
     * Nothing is returned.
     * @param call
     */
    public void receiveCall(Call call){
        callList.add(call);
    }

    /**
     * Puts getName, getAge, getGender, getAddress, getPhoneNumber, and getIssue in a string
     * The string is the returned.
     * @return the following string
     */
    public String toString(){
        return("Name: " + super.getName() + ", Age: " + super.getAge() + ", Gender: " + super.getGender() + ", Address: " + homeAddress + ", Phone: " + phoneNumber + ", Issue: " + issue);
    }


    /**
     * Method is not used reguarly because of the scope of the program.
     * @return null
     */
    public Queue<Call> getCallList(){
        return null;
    }

    /**
     * Method is not used reguarly because of the scope of the program.
     * @param callList
     */
    public void setCallList(Queue<Call> callList){

    }

    /**
     * Method is not used reguarly because of the scope of the program.
     *
     */
    public void denyCall(){

    }

}
