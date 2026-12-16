import java.util.LinkedList;
import java.util.Scanner;

/**
 * This class prings out the call log which is a linked list with calls as elements inside.

 */
public class CallLog{
    //doubly linked list
    private LinkedList<Call> log;
    public CallLog(){
        log = new LinkedList<>();
    }

    /**
     * * The user can use a scannar to move forward and back when inspecting the scanner.
     *  * X will move forward, and y will go back.
     *  * If there are no items in the linked list, "No calls in log" will be printed
     *  * When the index is at 0, "Start of log." will be printed
     *  * When the index is at its max, "End of log" will be printed
     */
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

    /**
     * Adds a call to the log.
     * @param call
     */

    public void addCall(Call call){
        log.add(call);
    }

    /**
     * Removes a call from the log.
     * @param call
     * @return
     */
    public Call removeCall(Call call){
        return log.remove(call) ? call : null; //added ? call : null because vscode told me to do so 
    }

    /**
     * Clears the entire log.
     */
    public void wipeLog(){
        log.clear();
    }

    /**
     * Returns the size of the log.
     * @return log.size()
     */
    public int size(){
        return log.size();
    }

    /**
     * Gets the call based on its index in the linked list.
     * @param index
     * @return
     */
    public Call getCall(int index){
        return log.get(index);
    }
}