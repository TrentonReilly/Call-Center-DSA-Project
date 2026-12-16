import java.util.LinkedList;
import java.util.Scanner;

public class CallLog{
    //doubly linked list
    private LinkedList<Call> log;
    public CallLog(){
        log = new LinkedList<>();
    }

    //naveed ngo 15 dec 2026 at 18:12 PST
    public void viewCallLog(){


        if (log.isEmpty()){
            System.out.println("No calls in the log.");
            return;
        }
        Scanner input = new Scanner(System.in);
        int index = 0;
        while(true){
            System.out.println("Log item #" + (index + 1) + " of " + log.size());
            log.get(index).displayCall();
            System.out.println("Call Log: (x to move forward and y to go back e to exit)");
            String choice = input.nextLine();
            if (choice.equals("x")){
                if (index < log.size() - 1){
                    index++;
                }
                else{
                    System.out.println("End of log.");
                }
            }
            else if (choice.equals("y")){
                if (index > 0) {
                    index--;
                }
                else{
                    System.out.println("Start of log.");
                }
            }
            else if (choice.equals("e")){
                break;
            }
            else{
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

    public int size(){
        return log.size();
    }

    public Call getCall(int index){
        return log.get(index);
    }
}