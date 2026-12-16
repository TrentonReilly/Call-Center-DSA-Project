/**
 *
 * The Call class represents a transmitted call from a receiver to a worker or vice versa.
 * The 5 variables are used in the class, being the receiver, caller, issueDifficulty, issueStatus, and worker.
 * there are methods with various tasks such as calling, displaying the call, declaring a call as resolved, etc.
 * author: Naveed Ngo, Trenton Reilly
 */

public class Call{
    private Contactable receiver;
    private Contactable caller;
    private int issueDiffuculty;
    private boolean issueStatus;
    private Worker worker;

    /**
     * Constructor to set up the objects' initial state
     * @param receiver
     * @param caller
     * @param issueDiffuculty
     */
    public Call(Contactable receiver, Contactable caller, int issueDiffuculty){
        this.receiver = receiver;
        this.caller = caller;
        this.issueDiffuculty = issueDiffuculty;
        issueStatus = false;
    }

    /**
     * prints out the caller name, receiver, issue, and the issue's difficulty.
     * the displayFace method displays a face of a male or female depending on the selected gender
     * the issue and its difficulty are also printed out
     * this also illistrates the call being received by the call center, and it is sent to a worker
     * if there is no worker, then the method prints out "Not answered yet."
     *
     */
    public void displayCall(){
        System.out.println("Caller:");
        System.out.println(caller.toString());
        caller.displayFace();
        System.out.println("Receiver:");
        System.out.println(receiver.toString());
        receiver.displayFace();
        System.out.println("IssueDiffuculty:" + issueDiffuculty + ", Issue resolved?: " + issueStatus);
        if(worker != null){
            System.out.println("Answered by:");
            System.out.println(worker.toString());
            worker.displayFace();
        }
        else{
            System.out.println("Not answered yet.");
        }
    }

    /**
     * returns the name of the receiver (string)
     * @return
     */
    public Contactable getReceiver(){
        return receiver;
    }

    /**
     * does NOT return anything, but it sets the person receiving the call
     * @param receiver
     */
    public void setReceiver(Contactable receiver){
        this.receiver = receiver;
    }

    /**
     * returns the name of the caller
     * @return
     */
    public Contactable getCaller(){
        return caller;
    }

    /**
     * returns an integer that determines the difficulty of the issue of the caller
     * scale of 1 to 3
     * @return
     */
    public int issueDifficulty(){
        return issueDiffuculty;
    }

    /**
     * declares the issue of the caller as true
     */
    public void fixIssue(){
        this.issueStatus = true;
    }

    /**
     * returns the name of the worker who will help the caller
     * @return
     */
    public Worker getWorker(){
        return worker;
    }

    /**
     * sets the worker helping the caller. does not return anything
     * @param worker
     */
    public void setWorker(Worker worker){
        this.worker = worker;
    }

    /**
     *
     * boolean that declares a caller's issue as solved
     * @return
     */
    public boolean isResolved(){
        return issueStatus;
    }
}
