public class Caller extends Person implements Contactable{
    public String getName(){
        return null;
    }
    public void setName(String newName){}

    public int getAge(){
        return -1;
    }
    public void setAge(int newAge);

    public char getGender(){
        return ‘x’;
    }
    public char setGender(Char gen){}

    public int issueDifficulty(){
        return -1;
    }
    public String getPhoneNumber(){return null;}
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress(){return null;}
    public void setHomeAddress(String newAddress);
    public void makeCall(Contactable receiver){}
    public void receiveCall(Contactable caller){}

}
