import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

public class RMIServerDemo {
    public static void main(String[] args) {
        try {
            // Start RMI registry on port 1099
            LocateRegistry.createRegistry(1099);

            // Instantiate and bind remote object
            RMIDemoImpl obj = new RMIDemoImpl();
            Naming.rebind("rmi://localhost:1099/rmiDemoObject", obj);

            System.out.println("RMI Server is running...");
        } catch (RemoteException | MalformedURLException e) {
            e.printStackTrace();
        }
    }
}

class RMIDemoImpl extends UnicastRemoteObject implements RMIDemoInterface {
    private static final long serialVersionUID = 1L;

    protected RMIDemoImpl() throws RemoteException {
        super();
    }

    @Override
    public String sayHello() throws RemoteException {
        return "Hello from RMI Server!";
    }

    @Override
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) throws RemoteException {
        return a - b;
    }

    @Override
    public int multiply(int a, int b) throws RemoteException {
        return a * b;
    }

    @Override
    public int divide(int a, int b) throws RemoteException {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}