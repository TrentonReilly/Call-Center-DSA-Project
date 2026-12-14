public class Caller extends Person implements Contactable{

    private String phoneNumber;
    private String homeAddress;


    public Caller(String name, int age, char gender, String homeAddress, String phoneNumber){
        super (name, age, gender);
        this.homeAddress = homeAddress;
        this.phoneNumber = phoneNumber;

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

    public void makeCall(Contactable receiver, String issue){

    }

    public void receiveCall(Call call){

    }

}
