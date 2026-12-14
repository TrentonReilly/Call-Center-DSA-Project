public class CallCenter implements Contactable{
    public void addWorker(Worker worker){}
    public void removeworker(Worker worker){}
    public void makeCall(Contactable receiver){}
    public void receiveCall(Contactable caller){}
    public void manageCallLog(){}
    public String getPhoneNumber(){return null;}
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress(){return null;}
    public void setHomeAddress(String newAddress);
}
