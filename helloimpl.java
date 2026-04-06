import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
public class helloimpl extends UnicastRemoteObject implements hello{
    protected helloimpl() throws RemoteException {
        super();
    }
    public String sayhello(){
        return "Hello from server!";
    }
}
