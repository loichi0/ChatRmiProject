/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat.server;

import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi.registry.LocateRegistry;

/**
 *
 * @author loichi_0
 */
public class ChatServerMain {

    public static void main(String[] args) {
        
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("Registre RMI démarré sur le port 1099.");

            ChatServerImpl server = new ChatServerImpl();

            String url = "rmi://localhost:1099/ChatServer";
            Naming.rebind(url, (Remote) server);

            System.out.println("Serveur de chat prêt. URL : " + url);

        }
        catch (Exception e) {
            System.err.println("Erreur grave du serveur : " + e.getMessage());
            e.printStackTrace();
        }
        
    }
    
}