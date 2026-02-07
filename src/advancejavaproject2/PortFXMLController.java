/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package advancejavaproject2;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author yigitt
 */
public class PortFXMLController implements Initializable {

    @FXML
    private Label lblTitlePort;
    @FXML
    private Label lblSubtitlePort;
    @FXML
    private Button btnPortOk;
    @FXML
    private Button btnPortCancel;
    @FXML
    private TextField txtInputPort;
    
    MultiThreadingServer server;
    Client client;
    private boolean isServerMode;

    /**
     * Initializes the controller class.
     */
    /*
    @author aral
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtInputPort.setText(""); // port kutusu boş başlar
    }
    
    public PortFXMLController(boolean isServerMode){
        this.isServerMode = isServerMode;
    }

    @FXML
    private void handleButtonPortOk(MouseEvent event) throws IOException, InterruptedException {
        //Port onaylandığında serveri başlatır
        String portString = txtInputPort.getText();

        if(portString == null || portString.isEmpty()){
            txtInputPort.setText("Please enter port number");
            return;
        }

        if(!portString.matches("^[0-9]+$")){
            txtInputPort.setText("Port value should be a number.");
            return;
        }
        try{
            Integer portNum = Integer.valueOf(portString);
            if(portNum < 1024 || portNum > 65535){
                txtInputPort.setText("Port must be between 1024 and 65535!");
                return;
            }
            if(isServerMode){
                server = new MultiThreadingServer();
                server.setPort(portNum);
                System.out.println("running server");
                Thread serverThread = new Thread(()->{
                    server.start(); // gui thread bloke olmasın diye ayrı threadde calıştırıyoruz cünkü server metoduna accept metodu blocking call.
                });
                serverThread.start(); //yeni thread oluşturur

                Thread.sleep(1000);

                if(!server.isServerRunning()) {
                    txtInputPort.setText("Server connection error");
                    return;
                }

                btnPortOk.setOpacity(0);
                btnPortOk.setDisable(true);
                lblSubtitlePort.setText("Server running on: ");
                txtInputPort.setDisable(true);

            }else{
                client = new Client();
                client.setPort(portNum);
                SceneManager.setClient(client);
                SceneManager.switchScene("IpFXML.fxml","Enter IP Adress");
            }
            
       

        }catch(Exception e){
            txtInputPort.setText("Port must be between 1024 and 65535!");

        }


    }

    @FXML
    private void handleButtonPortCancel(MouseEvent event) {
        if(isServerMode && server != null) {
            server.stop();
        }
        SceneManager.closeStage();
    }


}
