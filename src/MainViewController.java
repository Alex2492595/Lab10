import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;

public class MainViewController {

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        ToggleGroup tg = new ToggleGroup();
        smallItem.setToggleGroup(tg);
        mediumItem.setToggleGroup(tg);
        largeItem.setToggleGroup(tg);
        
        closeItem.setDisable(true);
        
        ContextMenu popup = new ContextMenu();
        MenuItem help = new MenuItem("Help");
        MenuItem inspect = new MenuItem("Inspect");
        popup.getItems().addAll(help, inspect);
        
        mainPane.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.SECONDARY) {
                popup.show(mainPane, e.getScreenX() - 50, e.getScreenY() - 25);
            }
        });
    }
    
    @FXML
    private Pane mainPane;
    
    @FXML
    private MenuItem closeItem;

    @FXML
    private MenuItem copyItem;

    @FXML
    private MenuItem findItem;

    @FXML
    private CheckMenuItem gridItem;

    @FXML
    private RadioMenuItem largeItem;

    @FXML
    private RadioMenuItem mediumItem;

    @FXML
    private MenuItem newItem;

    @FXML
    private MenuItem openItem;

    @FXML
    private MenuItem replaceItem;

    @FXML
    private MenuItem saveItem;

    @FXML
    private MenuItem searchMenu;

    @FXML
    private RadioMenuItem smallItem;

    @FXML
    void handleClose(ActionEvent event) {
        System.out.println("CLOSE has been pressed.");
        newItem.setDisable(false);
        openItem.setDisable(false);
        closeItem.setDisable(true);
        saveItem.setDisable(true);
    }

    @FXML
    void handleCopy(ActionEvent event) {
        System.out.println("Text has been copied.");
    }

    @FXML
    void handleFind(ActionEvent event) {
        System.out.println("FIND has been pressed.");
    }

    @FXML
    void handleGrid(ActionEvent event) {
        if (gridItem.isSelected()) 
            System.out.println("USE GRIDLINES selected.");
        else
            System.out.println("USE GRIDLINES unselected.");
    }

    @FXML
    void handleNew(ActionEvent event) {
        System.out.println("NEW has been pressed.");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
        saveItem.setDisable(false);
    }

    @FXML
    void handleOpen(ActionEvent event) {
        System.out.println("OPEN has been pressed.");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
        saveItem.setDisable(false);
    }

    @FXML
    void handleReplace(ActionEvent event) {
        System.out.println("REPLACE has been pressed.");
    }
    
    @FXML
    void handleSave(ActionEvent event) {
        System.out.println("SAVE AS has been pressed.");
    }

    @FXML
    void handleSizeLarge(ActionEvent event) {
        System.out.println("Size set to LARGE.");
        mediumItem.setSelected(false);
        smallItem.setSelected(false);
    }

    @FXML
    void handleSizeMedium(ActionEvent event) {
        System.out.println("Size set to MEDIUM.");
        largeItem.setSelected(false);
        smallItem.setSelected(false);
    }

    @FXML
    void handleSizeSmall(ActionEvent event) {
        System.out.println("Size set to SMALL.");
        mediumItem.setSelected(false);
        largeItem.setSelected(false);
    }

    public MenuItem getCloseItem() {
        return closeItem;
    }

    public MenuItem getCopyItem() {
        return copyItem;
    }

    public MenuItem getFindItem() {
        return findItem;
    }

    public MenuItem getNewItem() {
        return newItem;
    }

    public MenuItem getOpenItem() {
        return openItem;
    }

    public MenuItem getReplaceItem() {
        return replaceItem;
    }

    public MenuItem getSaveItem() {
        return saveItem;
    }
}
