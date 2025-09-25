
package fr.univartois.butinfo.ihm;

import java.io.IOException;

import fr.univartois.butinfo.ihm.controller.BombermanController;
import fr.univartois.butinfo.ihm.model.BombermanFacade;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {


    @Override
    public void start(Stage stage) throws IOException {
        // Il faut d'abord récupérer la description de la vue (au format FXML).
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/hello-view.fxml"));
        Parent viewContent = fxmlLoader.load();

        // Ensuite, on la place dans une Scene...
        Scene scene = new Scene(viewContent, 1060, 820);
        // que l'on place elle-même dans la fenêtre.
        stage.setScene(scene);

        // On peut ensuite donner un titre à la fenêtre.
        stage.setTitle("BOMBERMAN");
        BombermanController controller = fxmlLoader.getController();
        BombermanFacade facade = new BombermanFacade();
        controller.setFacade(facade);
        controller.initialise();
        facade.setInterface(controller);
        facade.initialiserJeu(controller);
        facade.setScene(scene);
        viewContent.setFocusTraversable(true);
        viewContent.setOnMouseClicked(e -> viewContent.requestFocus());
        
        
        // Enfin, on affiche la fenêtre.
        stage.show();
    }

 
    public static void main(String[] args) {
        launch();
    }

}
