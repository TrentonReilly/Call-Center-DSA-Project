import java.util.Queue;

/**
 * Here holds the methods that make up a contactable preson.
 * These represent traits of people that can interact with calls.
 */

public interface Contactable {
    public String getPhoneNumber();
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress();
    public void setHomeAddress(String newAddress);
    public void makeCall(Contactable receiver, int issueDiffuculty);
    public void denyCall();
    public void receiveCall(Call call);
    public Queue<Call> getCallList();
    public void setCallList(Queue<Call> callList);
    public void displayFace();

}
