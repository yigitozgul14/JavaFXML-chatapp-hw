/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package advancejavaproject2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author yigitt
 */
public class Client {
    private DataInputStream fromServer;
    private DataOutputStream toServer;
    private int port;
    private String hostName;
    private String userName;
    private Socket socket;
    private boolean isConnected = false;
    private List<String> connectedUsers = new ArrayList<>();
    private ChatFXMLController chatController;
    
    /*
    @author aral
    */
    public List<String> getConnectedUsers(){
        return connectedUsers;
    }
    /*
    @author aral
    */  
    public void setController(ChatFXMLController controller){
        this.chatController = controller;
    }
   
    public void setPort(Integer portNum) {
        this.port = portNum;
    }
   
    
    public Integer getPort(){
        return this.port;
    }

    
    public void setHostName(String hostString) {
        this.hostName = hostString;
    }
  
    public void setUsername(String userName) {
        this.userName = userName;
    }

    public String getUsername() {
        return this.userName;
    }

    public String getHostName() {
        return this.hostName;
    }

    public boolean isConnected() {
        return isConnected;
    }
    /*
    @author aral
    */
    //GUI'de kullanıcı listesi okumak için
    public DataInputStream getFromServer(){
        return fromServer;
    }
    /*
    @author yigitt and aral
    */
    public void start(){
        try {
            Socket s = new Socket(hostName, port);
            this.socket = s;
            fromServer = new DataInputStream(s.getInputStream());
            toServer = new DataOutputStream(s.getOutputStream());
            isConnected = true;

            if(userName != null){ // username'i server'a gönder
                toServer.writeUTF(userName);
                toServer.flush();
            }

            int userCount = fromServer.readInt();

            List<String> initialUsers = new ArrayList<>();
            for (int i = 0; i < userCount; i++) {
                String user = fromServer.readUTF();
                initialUsers.add(user);
            }
            this.connectedUsers = initialUsers;

            startMessageListener();
        } catch (Exception ex) {
            isConnected = false;
            ex.printStackTrace();
        }
    }
    /*
    @author aral
    */
    public void sendBroadcastMessage(String message){
        if(!isConnected){
            return;
        }
        
        try{
            toServer.writeUTF("BROADCAST");
            toServer.writeUTF(message);
            toServer.flush();
        }catch(IOException e){
            System.out.println("Broadcast message wasn't send: " + e.getMessage());
        }
    }
    /*
    @author aral
    */
    public void sendPrivateMessage(String recipient, String message){
        if(!isConnected){
            return;
        }
        
        try{
            toServer.writeUTF("PRIVATE");
            toServer.writeUTF(recipient);
            toServer.writeUTF(message);
            toServer.flush();
        }catch(IOException e){
            System.out.println("Private message wasn't send: " + e.getMessage());
        }
    }
    /*
    @author aral
    */
    private void startMessageListener(){
        // Serverdan gelen mesajları gercek zamanlı olarak alır
        Thread listenerThread = new Thread(() -> {
            try{
                while(isConnected){
                    String message = fromServer.readUTF();

                    if(chatController != null){
                        javafx.application.Platform.runLater(()->{
                            // Eğer mesaj "SYSTEM" ile başlıyorsa ve "bağlandı" içeriyorsa
                            if(message.startsWith("SYSTEM:") && message.contains("bağlandı")){
                                // Yeni kullanıcı adını çıkar ve ListView'e ekle
                                String newUser = message.replace("SYSTEM: ", "").replace(" bağlandı", "");
                                chatController.addUserToList(newUser);
                            }
                            chatController.addMessageToChat(message);
                        });
                    }
                }
            }catch(IOException e){
                System.out.println("Server connection lost: " + e.getMessage());
                isConnected = false;
            }
        });
        listenerThread.setDaemon(true); // arka planda çalıştır,program kapandığında kapatır
        listenerThread.start();

    }
    

    

}
