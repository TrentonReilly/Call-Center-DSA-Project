import java.util.LinkedList;
import java.util.Queue;

public class CallCenter implements Contactable{
    private Queue<Call> callList;
    public CallCenter(){
        callList = new LinkedList<>();
    }

    public void addWorker(Worker worker){}
    public void removeworker(Worker worker){}
    public void makeCall(Contactable receiver, String issue, int issueDiffuculty){
        receiver.receiveCall(new Call(receiver, this, issueDiffuculty));
    }

    public void receiveCall(Call call){
        callList.add(call);
    }
    public void manageCallLog(){}
    public String getPhoneNumber(){return null;}
    public Queue<Call> getCallList(){return null;}
    public void setCallList(Queue<Call> callList){}
    public void denyCall(){}

    public void setPhoneNumber(String newNumber) {

    }

    public String getHomeAddress(){return null;}

    public void setHomeAddress(String newAddress) {

    }
}
