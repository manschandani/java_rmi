import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class calcimplement extends UnicastRemoteObject implements calculator {
    protected calcimplement() throws RemoteException{
        super();
    }
    public int add(int a, int b) throws RemoteException{
        return a+b;
    }
    public int subtract(int a, int b) throws RemoteException{
        return a-b;
    }
    public int multiply(int a, int b) throws RemoteException{
        return a*b;
    }
    public double divide(int a, int b) throws RemoteException{
        return (double)a/b;
    }
}
