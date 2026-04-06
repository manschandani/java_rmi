package broadcast_messaging;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface clientcallback extends Remote{
    void receivemessage(String message) throws RemoteException;
}
