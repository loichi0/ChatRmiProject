/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat.client;

import chat.remote.RemoteClient;
import chat.remote.RemoteServer;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 *
 * @author loichi_0
 */
public class ClientMain {

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrez votre pseudo : ");
            String name = scanner.nextLine().trim();

            ChatClientImpl clientImpl = new ChatClientImpl(name);

            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            String url = "rmi://localhost:1099/ChatServer";
            RemoteServer server = (RemoteServer) Naming.lookup(url);

            server.registerClient(name, (RemoteClient) clientImpl);

            System.out.println("Connecté au serveur ! Tapez 'exit' pour quitter.");

            String message;
            while (true) {
                message = scanner.nextLine();

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                server.broadcastMessage(name, message);
            }

            server.unregisterClient(name);
            System.out.println("Déconnecté.");

            System.exit(0); 

        } catch (Exception e) {
            System.err.println("Erreur du client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}