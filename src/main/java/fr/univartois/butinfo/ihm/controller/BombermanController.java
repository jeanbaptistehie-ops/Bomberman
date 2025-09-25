package fr.univartois.butinfo.ihm.controller;

import java.net.URL;
import java.util.NoSuchElementException;

import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.BombermanFacade;
import fr.univartois.butinfo.ihm.model.InterfaceJeu;
import fr.univartois.butinfo.ihm.model.Player;
import fr.univartois.butinfo.ihm.model.Tile;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class BombermanController implements InterfaceJeu {
	

	private BombermanFacade facade;
	private InterfaceJeu interJeu;
	
    @FXML
    private Label nbBombes;

    @FXML
    private Label nbEnnemis;
    
    @FXML
	private GridPane grille;

    @FXML
    private Label pvJoueur;

    @FXML
    private Button reset;
    
    @FXML
    private StackPane zoneJeu;
	private Scene scene;
    
    @FXML
    void resetPartie(ActionEvent event) {
        grille.getChildren().removeIf(node -> {
            String id = node.getId();
            return id != null && (id.equals("player") || id.equals("enemy"));
        });
    	facade.initialiserJeu(this);
    }
   
    public void setFacade(BombermanFacade facade) {
    	this.facade = facade;
    }
    
    public void setScene(Scene scene) {
    	this.scene = scene;
    }	 
   
    private final String[] chemins = {
            "agent",
            "bomb",
            "bricks",
            "chest",
            "column-bomb",
            "explosion",
            "goblin",
            "guy",
            "heart",
            "large-bomb",
            "lawn",
            "minotaur",
            "punker",
            "rourke",
            "row-bomb",
            "wall",
        };
    
   
    public void initialise() {
        for (int i = 0; i < facade.getH(); i++) {
            for (int j = 0; j < facade.getL(); j++) {
                ImageView imageView = new ImageView();
                imageView.setFitWidth(50);
                imageView.setFitHeight(50);
                imageView.setPreserveRatio(true);
                grille.add(imageView, j, i);
                Tile tile = facade.getCarte().get(i, j);
                imageView.imageProperty().bind(Bindings.createObjectBinding(() -> loadImage(tile.getContent().getName()),tile.getContentProperty()));
                
            }
        }
        System.out.println("Map init");
    }
    
    private Image loadImage(String image) {
        try {
            URL url = getClass().getResource("/images/"+image+".png");
            return new Image(url.toExternalForm(), 50, 50, true, true);

        } catch (NullPointerException | IllegalArgumentException e) {
            throw new NoSuchElementException("Could not load image", e);
        }
    }

	public void mettreAJour(AbstractCharacter perso, int row, int column) {
		String characterId;
		if(perso instanceof Player) {
			characterId = "player";
		} else {
			characterId = "enemy";
		}
		ImageView image = new ImageView(new Image(getClass().getResourceAsStream("/images/" + perso.getName() + ".png")));
        image.setFitWidth(50);
        image.setFitHeight(50);
        image.setId(characterId);
        Node ancienneImage = grille.lookup("#" + characterId);
        grille.getChildren().remove(ancienneImage);
        grille.add(image, perso.getColumn(), perso.getRow());
	}
	public GridPane getGrille() {
		return grille;
	}
	public void afficherPerso(AbstractCharacter perso) {
		String chemins = switch(perso.getName()) {
			case "guy" -> "/images/guy.png" ;
			case "goblin" -> "/images/goblin.png" ;
			case "agent" -> "/images/agent.png" ;
			case "minotaur" -> "/images/minotaur.png" ;
			case "punker" -> "/images/punker.png" ;
			case "rourke" -> "/images/rourke.png" ;
			default -> null;
		};

		ImageView image = new ImageView(new Image(getClass().getResourceAsStream(chemins)));
		image.setFitWidth(50);
		image.setFitHeight(50);
		grille.add(image, perso.getColumn(), perso.getRow());
		IntegerProperty getRowPerso = perso.getRowProperty();
		IntegerProperty getColumnPerso = perso.getColumnProperty();
		getRowPerso.addListener((p, o, n) -> {
			GridPane.setConstraints(image, perso.getColumn(), n.intValue());
		});
		getColumnPerso.addListener((p, o, n) -> {
			GridPane.setConstraints(image, n.intValue(), perso.getRow());
		});
	}


}

