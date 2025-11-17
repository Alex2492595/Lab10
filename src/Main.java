//https://github.com/Alex2492595/Lab10

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 10
 * 14/11/2025
 */
public class Main extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("MainView.fxml"));
        Parent root = loader.load();
        
        MainViewController controller = loader.getController();

        controller.getNewItem().setAccelerator(KeyCombination.keyCombination("Ctrl+N"));
        controller.getOpenItem().setAccelerator(KeyCombination.keyCombination("Ctrl+O"));
        controller.getCloseItem().setAccelerator(KeyCombination.keyCombination("Ctrl+W"));
        controller.getSaveItem().setAccelerator(KeyCombination.keyCombination("Ctrl+S"));
        controller.getCopyItem().setAccelerator(KeyCombination.keyCombination("Ctrl+C"));
        controller.getFindItem().setAccelerator(KeyCombination.keyCombination("Ctrl+F"));
        controller.getReplaceItem().setAccelerator(KeyCombination.keyCombination("Ctrl+R"));
            
        Scene scene = new Scene(root);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }
}
