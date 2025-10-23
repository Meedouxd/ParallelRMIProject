import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RMIServer {
    public static void main(String[] args){
        try{

            RemoteExecutor greetingExecutorobj = new RemoteExecutor(); // instantiate the Remote Object
            LocateRegistry.createRegistry(1900);
            Naming.bind("rmi://localhost:1900/rand_greeting", greetingExecutorobj); // Bind and Register the object
        }catch (Exception e){
            System.out.println(e.getMessage()); // error handling (mandatory)
        }

    }
}
