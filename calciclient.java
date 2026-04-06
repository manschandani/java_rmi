import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class calciclient{
    public static void main(String[] args){
        try{
            Registry registry = LocateRegistry.getRegistry("localhost",2000);
            calculator stub= (calculator) registry.lookup("calculatorservice");

            int result = stub.add(5, 3);
            System.out.println("Addition: " + result);
            int result1= stub.subtract(5,3);
            System.out.println("Subtraction: " + result1);
            int result2= stub.multiply(5,3);
            System.out.println("Multiplication: " + result2);
            double result3= stub.divide(5,3);
            System.out.println("Division: " + result3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
