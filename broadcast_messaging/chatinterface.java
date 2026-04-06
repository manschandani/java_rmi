package broadcast_messaging;
import java.rmi.RemoteException;
import java.rmi.Remote;
public interface chatinterface extends Remote{
    void sendmessage(String message) throws RemoteException;
    
    void registerclient(chatinterface client) throws RemoteException;
};
