import java.util.LinkedList
import java.util.Scanner;<E>;

public class CallLog{
    //doubly linked list
    private LinkedList<Call> log;
    public CallLog(){
        log = new LinkedList<>();
    }

    public void viewCallLog(){
        Scanner input = new Scanner(System.in);
        while(true){
            //do this
        }
    }


    public void addCall(Call call){
        log.add(call);
    }

    public Call removeCall(Call call){
        return log.remove(call);
    }

    public void wipeLog(){
        log.clear();
    }
}
