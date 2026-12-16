import java.util.LinkedList;
import java.util.Queue;

public class CallCenter implements Contactable{
    private Queue<Call> callList;
    private Queue<Worker> workerReadyList;
    private Queue<Worker> workerOnBreakList;
    private CallLog callLog;
    private String phoneNumber;
    private String address;
    public CallCenter(String phoneNumber, String address){
        callList = new LinkedList<>();
        workerOnBreakList = new LinkedList<>();
        workerReadyList = new LinkedList<>();
        callLog = new CallLog();
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public void addWorker(Worker worker){
        workerReadyList.add(worker);
    }
    public void removeWorker(Worker worker){
        if(workerReadyList.contains(worker)) {
            workerReadyList.remove(worker);
        }
        else if(workerOnBreakList.contains(worker)) {
            workerOnBreakList.remove(worker);
        }
        else{
            System.out.println("Worker not found");
        }
    }
    public void makeCall(Contactable receiver, int issueDiffuculty){
        receiver.receiveCall(new Call(receiver, this, issueDiffuculty));
    }

    public void receiveCall(Call call){
        callList.add(call);
    }
    public void manageCallLog(){
        System.out.println("Managing call log:");
        callLog.viewCallLog();
        System.out.println("------------------");
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public Queue<Call> getCallList(){
        return callList;
    }
    public void setCallList(Queue<Call> callList){
        this.callList = callList;
    }
    public void denyCall(){
        if(callList.isEmpty()){
            System.out.println("No calls to deny");
            return;
        }
        callLog.addCall(callList.poll());
    }

    public void setPhoneNumber(String newNumber) {
        phoneNumber = newNumber;
    }

    public String getHomeAddress(){
        return address;
    }

    public void setHomeAddress(String newAddress) {
        address = newAddress;
    }
    public void displayFace(){
        System.out.println("---------------");
        System.out.println("| Call Center |");
        System.out.println("---------------");
    }

    public boolean hasWaitingCalls(){
        return !callList.isEmpty();
    }

    public void showNextCall(){
        if(callList.isEmpty()){
            System.out.println("No calls to show");
            return;
        }
        callList.peek().displayCall();
    }
    public void acceptCall(){
        if(callList.isEmpty()){
            System.out.println("No Calls to accept");
            return;
        }
        if(workerReadyList.isEmpty()){
            System.out.println("No Workers ready to accept");
            return;
        }
        Call call = callList.poll();
        Worker worker = workerReadyList.poll();
        call.setWorker(worker);
        if(worker.getWorkExperience() >= call.issueDifficulty()){
            call.fixIssue();
        }
        worker.addCallsAnswered();
        callLog.addCall(call);
        workerReadyList.add(worker); //goes to back of line so he doesnt have to immediately answer another call, gets a break :)
    }

    public void putOnBreak(Worker worker){
        if(workerReadyList.remove(worker)) {
            workerOnBreakList.add(worker);
        }
        else{
            System.out.println("Worker not found or already on break");
        }
    }
    public void returnFromBreak(Worker worker){
        if(workerOnBreakList.remove(worker)){
            workerReadyList.add(worker);
        }
        else{
            System.out.println("Worker isn't on break at the moment");
        }
    }
    public String toString(){
        return "Call Center info: Phone: " + phoneNumber + ", Address: " + address;
    }

    public CallLog getCallLog(){
        return callLog;
    }
    public Queue<Worker> getWorkerReadyList(){
        return workerReadyList;
    }
    public Queue<Worker> getWorkerOnBreakList(){
        return workerOnBreakList;
    }
}
