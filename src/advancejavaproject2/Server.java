/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package advancejavaproject2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author yigitt
 */
public class Server extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        SceneManager.setStage(stage);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PortFXML.fxml"));
        loader.setController(new PortFXMLController(true));
        
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setTitle("Enter port adress");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
