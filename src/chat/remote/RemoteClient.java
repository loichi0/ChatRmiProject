/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author loichi_0
 */
public interface RemoteClient extends Remote {
	void receiveMessage (String name, String message) throws RemoteException;
}
