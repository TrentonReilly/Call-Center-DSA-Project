import java.util.Queue;

public interface Contactable {
    public String getPhoneNumber();
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress();
    public void setHomeAddress(String newAddress);
    public void makeCall(Contactable receiver, String issue);
    public void denyCall();
    public void receiveCall(Call call);
    public Queue<Call> getCallList();
    public void setCallList(Queue<Call> callList);
    public void displayFace();

}
