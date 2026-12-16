
public class CallCenterTester {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean passOrFail){
        if(passOrFail){ passed++; System.out.println("PASS: " + name); }
        else{ failed++; System.out.println("FAIL: " + name); }
    }

    public static void main(String[] args){
        //automatic tester
        testNormalCalls();
        testEmptyCalls();
        testNotResolved();
        testNoWorkers();

        System.out.println("Passed: " + passed + "  Failed: " + failed);
    }

    private static void testNormalCalls(){
        System.out.println("--- Normal calls ---");
        CallCenter center = new CallCenter("123-4567", "Branham Ln 10");

        Worker naveed = new Worker("Naveed", 16, 'M', 1);
        Worker trenton = new Worker("Trenton", 10000, 'M', 3);
        Worker sam = new Worker("Sam", 20, 'F', 2);
        center.addWorker(naveed);
        center.addWorker(trenton);
        center.addWorker(sam);

        Caller c1 = new Caller("Mr. Turner", 5, 'M', "Branham Ln 11", "123-1111", "Browser not working");
        Caller c2 = new Caller("Billy", 16, 'F', "Branham ln 12", "123-2222", "Blue death screen");
        Caller c3 = new Caller("Nathan", 16, 'M', "Branham ln 13", "123-3333", "Internet not working");
        c1.makeCall(center, 1);
        c2.makeCall(center, 3);
        c3.makeCall(center, 2);

        //check status before sorting through the calls
        //checks callList, which is a queue
        check("3 calls waiting", center.getCallList().size() == 3);
        check("first caller is at the front", center.getCallList().peek().getCaller() == c1);

        while(center.hasWaitingCalls()){
            center.showNextCall();
            center.acceptCall();
        }

        //check callcenter status and call log status after going through calls
        //checks call log, which is a doubly linked list
        check("no calls left waiting", !center.hasWaitingCalls());
        check("log has 3 calls", center.getCallLog().size() == 3);
        check("Naveed answered call 1", center.getCallLog().getCall(0).getWorker() == naveed);
        check("Trenton answered call 2", center.getCallLog().getCall(1).getWorker() == trenton);
        check("Sam answered call 3", center.getCallLog().getCall(2).getWorker() == sam);
        check("call 1 resolved", center.getCallLog().getCall(0).isResolved());
    }
    //edge cases
    public static void testEmptyCalls(){
        System.out.println("--- Empty calls ---");
        CallCenter center = new CallCenter("123-4567", "Branham Ln 10");
        Worker naveed = new Worker("Naveed", 16, 'M', 1);
        center.addWorker(naveed);
        center.acceptCall();
        check("accept with no calls in the log does nothing", center.getCallLog().size() == 0);
        center.denyCall();
        check("deny with no calls in the log nothing", center.getCallLog().size() == 0);
        center.showNextCall();
        check("showNextCall with no calls in it does not crash", true);
    }
    public static void testNoWorkers(){
        System.out.println("--- No workers ---");
        CallCenter center = new CallCenter("123-4567", "Branham Ln 10");
        Caller c1 = new Caller("Mr. Turner", 5, 'M', "Branham Ln 11", "123-1111", "Browser not working");
        c1.makeCall(center, 2);
        center.acceptCall();
        check("call keeps working even though accepted with no workers", center.getCallList().size() == 1);
        center.denyCall();
        check("deny call is still logged even without workers", center.getCallLog().size() == 1);
        check("denied call has no worker for it in the call log", center.getCallLog().getCall(0).getWorker() == null);
    }
    public static void testNotResolved(){
        System.out.println("--- Not resolved ---");
        CallCenter center = new CallCenter("123-4567", "Branham Ln 10");
        Worker naveed = new Worker("Naveed", 16, 'M', 1);
        center.addWorker(naveed);
        Caller c1 = new Caller("Mr. Turner", 5, 'M', "Branham Ln 11", "123-1111", "Browser not working");
        c1.makeCall(center, 1);   // equal to experience, so should be resolved
        c1.makeCall(center, 2);   // above experience, so shouldnt be resolved
        c1.makeCall(center, 3);   // above experience, so shouldnt be resolved
        center.acceptCall();
        center.acceptCall();
        center.acceptCall();
        check("difficulty 1 resolved (equal counts)", center.getCallLog().getCall(0).isResolved());
        check("difficulty 2 not resolved with lvl 1 worker", !center.getCallLog().getCall(1).isResolved());
        check("difficulty 3 not resolved with lvl 1 worker", !center.getCallLog().getCall(2).isResolved());

    }

}