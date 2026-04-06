
import java.rmi.Remote;
import java.rmi.RemoteException;
public interface hello extends Remote{
    String sayhello() throws RemoteException;
}
