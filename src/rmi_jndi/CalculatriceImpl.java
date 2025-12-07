package rmi_jndi;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CalculatriceImpl extends UnicastRemoteObject implements Calculatrice{

	  protected CalculatriceImpl() throws RemoteException {
	        super();
	    }
	    @Override
	    public int add(int a, int b) throws RemoteException {
	        return a + b;
	    }
	    @Override
	    public int sub(int a, int b) throws RemoteException {
	        return a - b;
	    }
	    @Override
	    public int multiply(int a, int b) throws RemoteException {
	        return a * b;
	    }

	    @Override 
	    public double divide(int a, int b) throws RemoteException {
	        if (b == 0) {
	            throw new RemoteException("Division by zero is not allowed");
	        }
	        return (double) a / b;
	    }
}
