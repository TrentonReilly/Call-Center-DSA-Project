public class Call{
    private Contactable receiver;
    private Contactable caller;
    private int issueDiffuculty;
    private boolean issueStatus;
    private Worker worker;

    public Call(Contactable receiver, Contactable caller, int issueDiffuculty){
        this.receiver = receiver;
        this.caller = caller;
        this.issueDiffuculty = issueDiffuculty;
        issueStatus = false;
    }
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
    public Contactable getReceiver(){
        return receiver;
    }
    public void setReceiver(Contactable receiver){
        this.receiver = receiver;
    }
    public Contactable getCaller(){
        return caller;
    }
    public int issueDifficulty(){
        return issueDiffuculty;
    }
    public void fixIssue(){
        this.issueStatus = true;
    }
    public Worker getWorker(){
        return worker;
    }
    public void setWorker(Worker worker){
        this.worker = worker;
    }
    public boolean isResolved(){
        return issueStatus;
    }
}
