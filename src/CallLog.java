import java.util.LinkedList
import java.util.Scanner;<E>;

public class CallLog{
    //doubly linked list
    private LinkedList<Call> log;
    public CallLog(){
        log = new LinkedList<>();
    }

    import java.util.LinkedList;
import java.util.Scanner;

public class CallLog{

    public static void main(String[] args){

    }


    //doubly linked list
    private LinkedList<Call> log;
    public CallLog(){
        log = new LinkedList<>();
    }

    //naveed ngo 15 dec 2025 at 18:12 PST
    public void viewCallLog(){
        Scanner input = new Scanner(System.in);
        while(true){
            int index = 0;
            System.out.println("Call Log: (x to move forward and y to go back)");
            if (log.size() == 0){
                System.out.println("No calls in the log.");
                break;
            }
            System.out.println("Log item #" + index + ": " + log.get(index).toString());
            if (input.nextLine().equals("x")){
                index++;
                if (index >= log.size()){
                    System.out.println("End of log.");
                    break;
                }
            } else if (input.nextLine().equals("y")){
                index--;
                if (index < 0){
                    System.out.println("Start of log.");
                    break;
                }
            } else {
                System.out.println("Invalid input.");
            }
        }
    }


    public void addCall(Call call){
        log.add(call);
    }

    public Call removeCall(Call call){
        return log.remove(call) ? call : null; //added ? call : null because vscode told me to do so 
    }

    public void wipeLog(){
        log.clear();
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
