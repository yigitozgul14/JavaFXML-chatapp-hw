/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package advancejavaproject2;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author yigitt
 */
public class SceneManager {

    private static Stage stage;
    private static Client client;

    private static Scene newScene(Parent root) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void setClient(Client c) {
        client = c;
    }

    public static Client getClient() {
        return client;
    }

    public static void switchScene(String fxmlFile,String Title) throws IOException{
        Parent root = FXMLLoader.load(SceneManager.class.getResource(fxmlFile));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle(Title);
        stage.show();
    }

    public static void closeStage() {
        if(stage != null){
            stage.close();
        }
    }

}
