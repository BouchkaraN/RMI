package rmi_jndi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurRMI {
    public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");

            // Crée le registre RMI sur le port 1099 et récupère l'objet Registry
            Registry registry = LocateRegistry.createRegistry(1099);

            // Crée et publie le service
            Calculatrice calc = new CalculatriceImpl();
            registry.rebind("CalculatriceService", calc);

            System.out.println(">>> Serveur RMI : registre démarré sur le port 1099");
            System.out.println(">>> Service Calculatrice enregistré !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
