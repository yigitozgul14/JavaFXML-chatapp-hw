/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package advancejavaproject2;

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
public class UserNameFXMLController implements Initializable {

    @FXML
    private Label lblTitleUsername;
    @FXML
    private Label lblSubtitleUsername;
    @FXML
    private Button btnUsernameOk;
    @FXML
    private Button btnUsernameCancel;
    @FXML
    private TextField txtInputUsername;
    
    Client client;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        client = SceneManager.getClient();
        txtInputUsername.setText("");//kutuyu temizleme
    }    

    @FXML
    private void handleButtonUsernameOk(MouseEvent event) {
        String userName = txtInputUsername.getText();

        if(userName == null || userName.isEmpty()){
            txtInputUsername.setText("Please enter username");
            return;
        }

        if(!userName.matches("^[a-zA-Z]+$")){
            txtInputUsername.setText("Username should be text.");
            return;
        }
        try{
            client = SceneManager.getClient();
            if(client == null) {
                txtInputUsername.setText("Error: No client found");
                return;
            }
            client.setUsername(userName);

            // Client'ı ayrı thread'de başlat (MultiThreadingServer'da yaptığımız gibi)
            Thread clientThread = new Thread(() -> {
                client.start();
            });
            clientThread.setDaemon(true);
            clientThread.start();

            // Client.start() tamamlanana kadar bekle
            int waitCount = 0;
            while(!client.isConnected() && waitCount < 20) {
                Thread.sleep(100);
                waitCount++;
            }

            if(!client.isConnected()) {
                txtInputUsername.setText("Bağlantı başarısız!");
                return;
            }

            SceneManager.switchScene("ChatFXML.fxml","Chat Screen");

        }catch(Exception e){
            txtInputUsername.setText("Connection error: " + e.getMessage());

        }
    }

    @FXML
    private void handleButtonUsernameCancel(MouseEvent event) {
        SceneManager.closeStage();
    }

    
}
