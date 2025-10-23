import java.rmi.Naming;
import java.util.Random;

//Remote Client that will create an object that implements the interface
public class RMIClient {
    public static void main(String[] args){
        System.out.println("Starting RMI Client...");
        try{
            String greeting = ""; // to save the results from the remote method invocation

            RemoteServant remoteObjectAccess =
                    (RemoteServant) Naming.lookup("rmi://localhost:1900/rand_greeting"); // getting the object from the server

            // call the remote greeting method 10 times
            for(int i = 0; i < 10; i++){
                greeting = remoteObjectAccess.getRandomGreeting();
                System.out.printf("greeting %d: %s\n", i, greeting);
            }

            int[] randomList = new int[100];

            Random random = new Random();
            System.out.println("Filling random list");
            for(int i = 0; i < 100; i++){
                randomList[i] = random.nextInt(100);
                System.out.println(randomList[i]);
            }
            System.out.println("done filling random list");

            System.out.println("begin bubble sort");
            int[] randomListSorted;
            randomListSorted = remoteObjectAccess.bubbleSortList(randomList);
            System.out.println("Done bubble sort");
            for(int i = 0; i < 100; i++){
                System.out.printf("Sorted List at %d: %d\n", i, randomListSorted[i]);
            }

            System.out.println("Binary Search of 75:");

            int seventyFiveIndex = remoteObjectAccess.binarySearchIndex(randomListSorted, 75);

            if(seventyFiveIndex == -1){
                System.out.println("75 not found in the list :(");
            }else{
                System.out.printf("75 found at index %d\n", seventyFiveIndex);
            }



        }catch(Exception e){ // if we get an exception
            System.out.println("An Error Occured:");
            System.out.println(e.getMessage());
        }

    }
}
