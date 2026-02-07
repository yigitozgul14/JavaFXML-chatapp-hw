/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package advancejavaproject2;

import java.net.URL;
import java.util.ResourceBundle;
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
public class IpFXMLController implements Initializable {

    @FXML
    private Label lblTitleIP;
    @FXML
    private Label lblSubtitleIP;
    @FXML
    private Button btnIPOk;
    @FXML
    private Button btnIPCancel;
    @FXML
    private TextField txtInputIP;
    @FXML
    private Label lblEmptyField;
    
    
    Client client;

    /**
     * Initializes the controller class.
     */
    /*
    @author aral
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtInputIP.setText(""); // Ip alanı boş olarak başlar
        
    }    

     /*
    @author yigit
    */
    @FXML
    private void handleButtonIPOk(MouseEvent event) {
        String hostString = txtInputIP.getText();

        if(hostString == null || hostString.isEmpty()){
            txtInputIP.setText("Please enter host name");
            return;
        }

        if(!hostString.matches("^[a-zA-Z0-9.]+$")){
            txtInputIP.setText("Host name should be text or IP.");
            return;
        }
        try{
            client = SceneManager.getClient();
            if(client == null) {
                client = new Client();
            }
            client.setHostName(hostString.toLowerCase());
            SceneManager.setClient(client);
            SceneManager.switchScene("UserNameFXML.fxml","Enter Username");

        }catch(Exception e){
            txtInputIP.setText("An exception occured");

        }
    }

    @FXML
    private void handleButtonIPCancel(MouseEvent event) {
        SceneManager.closeStage();
    }
    
}
