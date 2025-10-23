import java.rmi.*;
import java.rmi.server.*;
import java.util.Random;

// implementation of the methods
public class RemoteExecutor extends UnicastRemoteObject implements RemoteServant {

    public final String[] greetings = {"Hello From RMI!", "Hi, what are you doing?", "Bonjour! Do you speak French?",
            "Nice to see you today!", "Good day to you Sir/Madame!"};

    protected RemoteExecutor() throws RemoteException {
        super();
    }

    public String getRandomGreeting() throws RemoteException {
        Random random = new Random();
        int randInt = random.nextInt(5);
        return greetings[randInt];
    }


    public int[] bubbleSortList(int[] unsorted) throws RemoteException {
        System.out.println("bubbleSortList()");

        int[] returnList = unsorted;

        System.out.println("Return List Length: " + returnList.length);
        System.out.println("Return list: ");

        for(int i : returnList){
            System.out.println(i);
        }

        for(int i = 0; i < returnList.length; i++){
            for(int j = i+1; j < returnList.length; j++){
                if(returnList[i] > returnList[j]){
                    int temp = returnList[i];
                    returnList[i] = returnList[j];
                    returnList[j] = temp;
                }
            }
        }

        return returnList;
    }

    @Override
    public int binarySearchIndex(int[] sortedList, int needle) throws RemoteException {
        int leftIndex = 0;
        int rightIndex = sortedList.length - 1;



        while(leftIndex <= rightIndex){
            int middle = (leftIndex + rightIndex) / 2;

            if(sortedList[middle] == needle){
                return middle;
            }
            else if(sortedList[middle] > needle){
                rightIndex = middle - 1;

            }else if(sortedList[middle] < needle){
                leftIndex = middle+1;
            }
        }

        return -1;
    }
}
