/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat.client;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import chat.remote.RemoteClient;

/**
 *
 * @author loichi_0 
 */
public class ChatClientImpl extends UnicastRemoteObject implements RemoteClient {
	private final String name;
	
	public ChatClientImpl(String name) throws RemoteException {
		super();
		this.name = name;
	}
	
	@Override
	public void receiveMessage(String name, String message) throws RemoteException {
		if (!name.equals(this.name)) {
			System.out.println("<" + name + ">: " + message);
		}
	}
}