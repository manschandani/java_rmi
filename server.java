import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class server{
    public static void main(String[] args) {
        try {
            helloimpl obj = new helloimpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("HelloService", obj);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}