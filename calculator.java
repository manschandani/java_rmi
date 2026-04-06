import java.rmi.Remote;
public interface calculator extends Remote{
    int add(int a, int b) throws java.rmi.RemoteException;
    int subtract(int a, int b) throws java.rmi.RemoteException;
    int multiply(int a, int b) throws java.rmi.RemoteException;
    double divide(int a, int b) throws java.rmi.RemoteException;
    
}
