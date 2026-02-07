/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package advancejavaproject2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author yigitt
 */
public class MultiThreadingServer {
    private int port;
    private boolean isServerRunning = false;
    private ServerSocket serverSocket;
    /*
    @author aral
    */
    private List<HandleAClient> connectedClients = new ArrayList<>();
   
    public synchronized void addClient(HandleAClient client){
        connectedClients.add(client);
    }
    public synchronized void removeClient(HandleAClient client){
        connectedClients.remove(client);
    }    
    /*
    @author aral
    */
    //Tüm clientlara mesaj gönderme
    public synchronized void broadcastMessage(String senderUsername, String message){
        for(HandleAClient c : connectedClients){
            c.sendMessage(senderUsername + ": " + message);
        }
    }
    /*
    @author aral
    */
    //Belirli bir clienta mesaj gönderme
    public synchronized void sendPrivateMessage(String from, String to, String message){
        for(HandleAClient c : connectedClients){
            if(c.getUsername().equals(to)){
                c.sendMessage("[Private from " + from + "]: " + message);
            }
        }
    }
    /*
    @author aral
    */
    public synchronized List<String> getConnectedUsernames(){
        List<String> list = new ArrayList();
        for(HandleAClient c : connectedClients){
            list.add(c.getUsername());
        }
        return list;
        
    }

    public void setPort(Integer portNum){
        this.port = portNum;
    }
    public Integer getPort(){
        return this.port;
    }

    public boolean isServerRunning(){
        return isServerRunning;
    }

    /*
    @author yigit
    */
    public void stop() {
        isServerRunning = false;
        try {
            if(serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    /*
    @author yigit
    */
    public void start() {
        try{
            this.serverSocket = new ServerSocket(port);
            isServerRunning = true;

            while(isServerRunning){
                Socket s = serverSocket.accept(); //client bağlantısını bekler
                InetAddress inetAddress = s.getInetAddress();
                HandleAClient task = new HandleAClient(s);
                new Thread(task).start(); //readUTF blocking call oldugu icin ana threadde calıştırmamak adına her client icin bir thread oluşturuyoruz  
            }

        }catch(Exception e){
            isServerRunning = false;
            e.printStackTrace();
        }

    }
        /*
        @author yigitt and aral
        */
       class HandleAClient implements Runnable {
        //client işleyici
        private Socket socket; // A connected socket
        private DataInputStream input;
        private DataOutputStream output;
        private String username;

        public HandleAClient(Socket socket) {
            this.socket = socket;
        }
        /*
        @author aral
        */
        public String getUsername(){
            return username;
        }
        
        /*
        @author aral
        */
        public void sendMessage(String message){
            try{
                output.writeUTF(message);
                output.flush();
            }catch(IOException e){
                System.out.println("Message wasn't send: " + e.getMessage());
            }
        }
        /*
        @author yigitt and aral
        */
        public void run() {
            try {
                input = new DataInputStream(socket.getInputStream());
                output = new DataOutputStream(socket.getOutputStream());

                username = input.readUTF();

                addClient(this);

                //kullanıcıya bağlı kullanıcı listesini gönder
                List<String> users = getConnectedUsernames();
                output.writeInt(users.size());
                for (String u : users) {
                    output.writeUTF(u);
                }
                output.flush();

                // Şimdi broadcast yap
                broadcastMessage("SYSTEM", username + " bağlandı");

                //Mesajları dinle
                while (true) {
                    String type = input.readUTF(); // "BROADCAST" veya "PRIVATE"

                    if (type.equals("BROADCAST")) {
                        String msg = input.readUTF();
                        broadcastMessage(username, msg);

                    } else if (type.equals("PRIVATE")) {
                        String target = input.readUTF();
                        String msg = input.readUTF();
                        sendPrivateMessage(username, target, msg);
                    }
                }

            }catch (IOException e) {
            removeClient(this);
            }
        }
    }  
}
