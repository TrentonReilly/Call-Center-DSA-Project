public class Call{
    private Contactable receiver;
    private Contactable caller;
    private int issueDiffuculty;

    public Call(Contactable receiver, Contactable caller, int issueDiffuculty){
        this.receiver = receiver;
        this.caller = caller;
        this.issueDiffuculty = issueDiffuculty;
    }
    public void displayCall(){
        System.out.println("Caller:");
        System.out.println(caller.toString());
        caller.displayFace();
        System.out.println("Receiver:");
        System.out.println(receiver.toString());
        receiver.displayFace();
        System.out.println("IssueDiffuculty:" + issueDiffuculty);
    }
    public Contactable getReceiver(){
        return receiver;
    }
    public Contactable getCaller(){
        return caller;
    }
    public int issueDifficulty(){
        return issueDiffuculty;
    }
}
