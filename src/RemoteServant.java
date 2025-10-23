import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteServant extends Remote {
    public String getRandomGreeting() throws RemoteException; // defining the methods we can use
    public int[] bubbleSortList(int[] unsorted) throws RemoteException;
    public int binarySearchIndex(int[] sortedList, int needle) throws RemoteException;
}
