import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class calciserver{
    public static void main(String[] args){
        try{
            calcimplement obj = new calcimplement();
            Registry registry = LocateRegistry.createRegistry(2000);
            registry.rebind("calculatorservice",obj);
            System.out.println("Calculator Server is ready...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}