public class Call{
    private Worker worker;
    private Caller caller;
    private int issueDiffuculty;

    public Call(Worker worker, Caller caller, int issueDiffuculty){
        this.worker = worker;
        this.caller = caller;
        this.issueDiffuculty = issueDiffuculty;
    }
    public void displayCall(){
        System.out.println("Caller:");
        System.out.println(caller.toString());
        caller.displayFace();
        System.out.println("Worker:");
        System.out.println(worker.toString());
        worker.displayFace();
        System.out.println(caller.getIssue());
        System.out.println("IssueDiffuculty:" + issueDiffuculty);
    }
    public Worker getWorker(){
        return worker;
    }
    public Caller getCaller(){
        return caller;
    }
    public int issueDifficulty(){
        return issueDiffuculty;
    }
}
