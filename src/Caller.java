public class Caller extends Person implements Contactable{

    private String phoneNumber;
    private String homeAddress;
    private String issue;


    public Caller(String name, int age, char gender, String homeAddress, String phoneNumber, String issue;){
        super (name, age, gender);
        this.homeAddress = homeAddress;
        this.phoneNumber = phoneNumber;
        this.issue = issue;

    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String newNumber) {
        this.phoneNumber = newNumber;
    }

    public String getHomeAddress(){
        return homeAddress;
    }
    public void setHomeAddress(String newAddress){
        this.homeAddress = newAddress;
    }

    public String getIssue(){
        return issue;
    }
    public void setIssue(String newIssue){
        this.issue = newIssue;
    }

    public void makeCall(Contactable receiver, String issue){

    }

    public void receiveCall(Call call){

    }

    public String toString(){
        return("Name: " + super.getName() + ", Age: " + super.getAge() + ", Gender: " + super.getGender() + ", Address: " + homeAddress + ", Phone: " + phoneNumber);
    }

}
