# Projet Calculatrice RMI

## Présentation
Ce projet montre une **calculatrice simple avec Java RMI** (Remote Method Invocation).  
Le client peut demander au serveur d’effectuer des opérations arithmétiques : addition, soustraction, multiplication et division.  

Le projet gère également les exceptions, comme la **division par zéro**.

---

## Structure du projet

- `Calculatrice.java`  
  Définit l’interface distante avec les méthodes : `add`, `sub`, `multiply`, `divide`.  
  Chaque méthode déclare `throws RemoteException` car elle peut échouer si le réseau rencontre un problème.

- `CalculatriceImpl.java`  
  Implémente l’interface `Calculatrice`.  
  Étend `UnicastRemoteObject` pour que l’objet puisse être appelé à distance par le client.  
  Contient la logique réelle pour toutes les opérations.

- `ServeurRMI.java`  
  Crée l’objet calculatrice et le publie dans le registre RMI.  
  Démarre le registre RMI sur le port `1099` et enregistre le service sous le nom `CalculatriceService`.

- `ClientRMI.java`  
  Se connecte au registre RMI, récupère le service calculatrice et permet à l’utilisateur de faire des opérations.  
  Lit les nombres via `Scanner` et affiche les résultats.

---

## Comment exécuter

1. Lancer le serveur :  java rmi_jndi.ServeurRMI

2. Lancer le client dans un autre terminal : java rmi_jndi.ClientRMI

