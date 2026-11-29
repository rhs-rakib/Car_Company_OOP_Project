package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.*;

public class loginViewController
{
    @javafx.fxml.FXML
    private PasswordField passwordTF;
    @javafx.fxml.FXML
    private TextField idTF;
    @javafx.fxml.FXML
    private Label errorMessaeLabel;
    @javafx.fxml.FXML
    private AnchorPane mainPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loginButtonOnMouseClicked() {
        File f;
        if (idTF.getText().length() == 7){
            f = new File("customerFile.bin");
            try{
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                while(true){
                    try{
                        Customer c = (Customer) ois.readObject();
                        if (c.getId() == Integer.parseInt(idTF.getText()) && c.getPassword().equals(passwordTF.getText())){
                            FXMLLoader myLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/customerDashboard.fxml"));
                            Node node = myLoader.load();
                            mainPane.getChildren().setAll(node);
                            return;
                        }
                    }
                    catch(EOFException eof){
                        errorMessaeLabel.setText("ID & Password doesn't match!");
                        break;
                    }
                }
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        else if(idTF.getText().length() == 4){
            f = new File("executiveFile.bin");
            try{
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                while(true){
                    try{
                        salesExecutive e = (salesExecutive) ois.readObject();
                        if (e.getId() == Integer.parseInt(idTF.getText()) && e.getPassword().equals(passwordTF.getText())){
                            FXMLLoader myLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/salesExecutiveDashboard.fxml"));
                            Node node = myLoader.load();
                            mainPane.getChildren().setAll(node);
                            return;
                        }
                    }
                    catch(EOFException eof){
                        errorMessaeLabel.setText("ID & Password doesn't match!");
                        break;
                    }
                }
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }

    }
}