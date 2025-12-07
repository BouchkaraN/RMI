package rmi_jndi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculatrice extends Remote {
	int add(int a, int b) throws RemoteException;
    int sub(int a, int b) throws RemoteException;
    int multiply(int a, int b) throws RemoteException;
    double divide(int a, int b) throws RemoteException;
}
