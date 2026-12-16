import java.util.LinkedList;
import java.util.Queue;

/**
 * this is the class holding the variables, objects, and tasks for a function alcall center.
 * this call center is responsible for receiving and sending calls, adding and removing workers, and managing calls
 */
public class CallCenter implements Contactable{
    private Queue<Call> callList;
    private Queue<Worker> workerReadyList;
    private Queue<Worker> workerOnBreakList;
    private CallLog callLog;
    private String phoneNumber;
    private String address;

    /**
     * Constructs a call center setup with a list of calls, workers that are ready and on break, and tracks of addresses and phone numbers
     * @param phoneNumber
     * @param address
     */
    public CallCenter(String phoneNumber, String address){
        callList = new LinkedList<>();
        workerOnBreakList = new LinkedList<>();
        workerReadyList = new LinkedList<>();
        callLog = new CallLog();
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    /**
     * Adds a worker to the workerReadyList
     * @param worker
     */
    public void addWorker(Worker worker){
        workerReadyList.add(worker);
    }

    /**
     * Removes a worker from the workerReadyList. if there is no worker, "Worker not found" will be printed out.
     * @param worker
     */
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

    /**
     * This method creates a call with a receiver receing the call.
     * The call contains the receiver and issue difficulty.
     * THis call does not return anything.
     * @param receiver
     * @param issueDiffuculty
     */
    public void makeCall(Contactable receiver, int issueDiffuculty){
        receiver.receiveCall(new Call(receiver, this, issueDiffuculty));
    }

    /**
     * This receives the call, and the call is added to the call list.
     * @param call
     */
    public void receiveCall(Call call){
        callList.add(call);
    }

    /**
     * This opens the call log by calling the view call log.
     * The two print lines are for looks and user experience.
     * The method does not return anything.
     */
    public void manageCallLog(){
        System.out.println("Managing call log:");
        callLog.viewCallLog();
        System.out.println("------------------");
    }

    /**
     * This method obtains the phone number of the caller.
     * @return phoneNumber
     */
    public String getPhoneNumber(){
        return phoneNumber;
    }

    /**
     * This returns the call list queue.
     * @return call list
     */
    public Queue<Call> getCallList(){
        return callList;
    }

    /**
     * This sets the call list. This does not return anything.
     * @param callList
     */
    public void setCallList(Queue<Call> callList){
        this.callList = callList;
    }

    /**
     * Instead of adding to the call list queue, this removes the latest call in the queue.
     * If there are no more calls remaining, "No calls to deny" is printed
     */
    public void denyCall(){
        if(callList.isEmpty()){
            System.out.println("No calls to deny");
            return;
        }
        callLog.addCall(callList.poll());
    }

    /**
     * This gets the phone number of the caller and becomes to the variable newNumber.
     * @param newNumber
     */
    public void setPhoneNumber(String newNumber) {
        phoneNumber = newNumber;
    }

    /**
     * This obtains the string of the home address of the caller.
     * @return
     */
    public String getHomeAddress(){
        return address;
    }
    /**
     * This sets the address of a caller. Nothing is returned.
     * @param newAddress
     */
    public void setHomeAddress(String newAddress) {
        address = newAddress;
    }

    /**
     * This prints out the intro of the displayFace method.
     * When ran, it gives a stylistic introduction to the program.
     * This is purely for aesthetic purposes.
     * Nothing is returned.
     */
    public void displayFace(){
        System.out.println("---------------");
        System.out.println("| Call Center |");
        System.out.println("---------------");
    }

    /**
     * Returns that the call list is not empty.
     * @return callList.isEmpty()
     */
    public boolean hasWaitingCalls(){
        return !callList.isEmpty();
    }

    /**
     * If available, this prints the call in the head of the queue.
     * Nothing is returned.
     */
    public void showNextCall(){
        if(callList.isEmpty()){
            System.out.println("No calls to show");
            return;
        }
        callList.peek().displayCall();
    }

    /**
     * If there is no call to accept, "No Calls to Accept" is printed out
     * If there are no workers in the workerReadyList, "No Workers ready to accept" is printed out
     * A call and worker is removed from the call list and workerReadyList
     * This is so the worker is assigned to the call
     * Nothing is returned
     * After the call is accepted, the worker returns back to the back of the workerReadyList
     */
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

    /**
     * If a worker is removed from the workerReadyList, a worker is added to the workerOnBreakList
     * If there are no workers removed from the workerReadyList, "Worker not found or already on break" is printed
     * Nothing is returned.
     * @param worker
     */
    public void putOnBreak(Worker worker){
        if(workerReadyList.remove(worker)) {
            workerOnBreakList.add(worker);
        }
        else{
            System.out.println("Worker not found or already on break");
        }
    }

    /**
     * If there is a worker removed form the workerOnBreakList, a worker is added to the workerReadyList.
     * Otherwise, "Worker isn't on break at the meomnt" is printed
     * Nothing is returned.
     * @param worker
     */
    public void returnFromBreak(Worker worker){
        if(workerOnBreakList.remove(worker)){
            workerReadyList.add(worker);
        }
        else{
            System.out.println("Worker isn't on break at the moment");
        }
    }

    /**
     * puts the variables phoneNumber and address in one string
     * @return phoneNumber, address
     */
    public String toString(){
        return "Call Center info: Phone: " + phoneNumber + ", Address: " + address;
    }

    /**
     * retuns the call log
     * @return call log
     */
    public CallLog getCallLog(){
        return callLog;
    }

    /**
     * returns the queue of ready workers
     * @return workerReadyLIst
     */
    public Queue<Worker> getWorkerReadyList(){
        return workerReadyList;
    }

    /**
     * Returns the queue of workers on their break
     * @return
     */
    public Queue<Worker> getWorkerOnBreakList(){

        return workerOnBreakList;
    }
}
