package advancejavaproject2;


import advancejavaproject2.Client;
import advancejavaproject2.SceneManager;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author yigitt
 */
public class ChatFXMLController implements Initializable {

    @FXML
    private TextArea txtAreaChat;
    @FXML
    private TextField txtInputChat;
    @FXML
    private ListView<String> lvwChat;
    @FXML
    private CheckBox chkBroadcast;
    
    private Client client;
    private String selectedUser; //ListView'dan seçilen kullanıcı

    /**
     * Initializes the controller class.
     */
    /*
    @author aral + yigit
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        client = SceneManager.getClient();
        client.setController(this);

        if(client != null){
            try{
                // Client.start() henüz tamamlanıyor olabilir, biraz daha bekle
                int waitCount = 0;
                while(client.getConnectedUsers().isEmpty() && waitCount < 10) {
                    Thread.sleep(100);
                    waitCount++;
                }

                List<String> users = client.getConnectedUsers(); // Client'da okunan kullanıcı listesi

                if(users != null && !users.isEmpty()){
                    for(String user : users) {
                    }
                    ObservableList<String> obsUsers = FXCollections.observableArrayList(users);
                    lvwChat.setItems(obsUsers);
                }
            }catch(Exception e){
                System.out.println("User list can't load: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }   
    /*
    @author aral
    */
    public void addMessageToChat(String message){
        txtAreaChat.appendText(message + "\n");
    }

    /*
    @author aral + yigit
    */
    public void addUserToList(String username){
        ObservableList<String> items = lvwChat.getItems();
        if(items != null && !items.contains(username)){
            items.add(username);
        }
    }
    /*
    @author aral
    */
    @FXML
    private void handleTextInputChat(ActionEvent event) {
        String message = txtInputChat.getText();
        
        if(message == null || message.trim().isEmpty()){ // Mesaj boşsa
            return;
        }
        
        if(chkBroadcast != null && chkBroadcast.isSelected()){ // Broadcast yapar ve return sayesinde private olarak tekrar atmaya çalışmaz
            if(client != null){
                client.sendBroadcastMessage(message);
            }
            addMessageToChat("You(Broadcast): " + message);
            txtInputChat.clear();
            return;
        }
        if(selectedUser == null){ // Kullanıcı seçilmemişse
            addMessageToChat("[ERROR]Please select a user");
            txtInputChat.clear();
            return;
        }
        
        if(client != null){ //mesajı seçili kullanıcııya gönder
            client.sendPrivateMessage(selectedUser, message);
        }
        
        addMessageToChat("You -> "+ selectedUser + ": " + message);// mesajı chatte göster
        txtInputChat.clear();
        
        
    }
    /*
    @author aral
    */
    @FXML
    private void handleListviewChat(MouseEvent event) {// lvw dan kullanıcı seçince çalıştır
        selectedUser = lvwChat.getSelectionModel().getSelectedItem();
        if(selectedUser != null){
            addMessageToChat("Selected User: " + selectedUser);
        }
    }
    
}
