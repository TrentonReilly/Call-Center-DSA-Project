import java.util.Scanner;
public class CallCenterDriver {
    public static void main(String[] args){
        CallCenter center = new CallCenter("123-1111", "Branham ln 63294");
        // starting stuff so the driver can have things to manage.
        center.addWorker(new Worker("Naveed", 16, 'M', 1));
        center.addWorker(new Worker("Trenton", 17, 'M', 3));
        center.addWorker(new Worker("Sam", 20, 'F', 2));
        new Caller("Mr. Turner", 45, 'M', "Branham Ln 11", "123-1111", "Browser not working").makeCall(center, 1);
        new Caller("Billy", 16, 'F', "Branham Ln 12", "123-2222", "Blue screen of death").makeCall(center, 3);
        new Caller("Nathan", 16, 'M', "Branham Ln 13", "123-3333", "Internet not working").makeCall(center, 2);

        System.out.println("You are now managing/driving the call center!");
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("Choose your choice: (input the number)");
            System.out.println("1. See next caller!");
            System.out.println("2. Accept call!");
            System.out.println("3. Deny call! wow");
            System.out.println("4. Put a worker on break!");
            System.out.println("5. Bring a worker back from break!");
            System.out.println("6. View call log!");
            System.out.println("7. to end!");
            String choice = input.nextLine();
            if(choice.equals("7")){
                System.out.println("Thanks for trying our program!");
                break;
            }
            else if(choice.equals("1")){
                //see next caller
                center.showNextCall();
                System.out.println("Done!");
            }
            else if(choice.equals("2")){
                //accept call
                center.acceptCall();
                System.out.println("Done!");
            }
            else if(choice.equals("3")){
                //deny call
                center.denyCall();
                System.out.println("Done!");
            }
            else if(choice.equals("4")){
                //put a worker on break
                if(!center.getWorkerReadyList().isEmpty()) {
                    center.putOnBreak(center.getWorkerReadyList().peek());
                }
                else{
                    System.out.println("No workers are working? quickly bring them back from break.");
                }
                System.out.println("Done!");

            }
            else if(choice.equals("5")){
                //bring a worker back from break
                if(!center.getWorkerOnBreakList().isEmpty()){
                    center.returnFromBreak(center.getWorkerOnBreakList().peek());
                }
                else{
                    System.out.println("Awesome! No workers on break, (they dont deserve it)");
                }
                System.out.println("Done!");
            }
            else if(choice.equals("6")){
                //View call log
                center.manageCallLog();
            }
            else{
                System.out.println("Invalid choice!");
            }
        }
    }
}
