import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            hello stub = (hello) registry.lookup("HelloService");

            String response = stub.sayhello();
            System.out.println("server says:"+ response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}