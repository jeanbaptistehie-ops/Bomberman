package fr.univartois.butinfo.ihm.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import fr.univartois.butinfo.ihm.controller.BombermanController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BombermanFacade {
	 
		
	 private InterfaceJeu interJeu;
	 private BombermanController controller;
	 private Player perso;
	 private static final int MAXH = 15;
	 private static final int MAXL = 15;
	 private GameMap carte  = GameMapFactory.createMapWithRandomBrickWalls(MAXH, MAXL, 1);
	 private List<Enemy> enemies = new ArrayList<>(); 
	 private Scene scene;
	 
	 Random r = new Random();
	 
	 public void setScene(Scene scene) {
		 this.scene = scene;
		 this.scene.setOnKeyPressed(event -> {
			 switch(event.getCode()) {
			 case UP -> deplacer(perso,"UP");
			 case DOWN -> deplacer(perso,"DOWN");
			 case LEFT -> deplacer(perso,"LEFT");
			 case RIGHT -> deplacer(perso,"RIGHT");
			 }
		 });
	 }

	 public GameMap getCarte() {
		 return carte;
	 }
 	 public int getH() {
 		 return MAXH;
 	 }
 	 public int getL() {
 		 return MAXL;
 	 }
	 public void setInterface(InterfaceJeu interJeu) {
	        this.interJeu = interJeu;
	 }
	 
	 public void initialiserJeu(BombermanController controller) {
		 	this.controller = controller;
		 	perso = new Player(this);
		 	controller.setFacade(this);
		 	placerPerso(perso);
		 	placerEnnemis(5);

	 }
	 public void placerPerso(Player character) {
		 
		 List<Tile> tuile = carte.getEmptyTiles();
		 Tile tuileChoisie = tuile.get(new Random().nextInt(tuile.size()));
		 character.setPosition(tuileChoisie.getRow(), tuileChoisie.getColumn());
		 interJeu.afficherPerso(character);
	 }
	 
	 public void placerEnnemis(int max) {
		 final String[] ennemyName = {"agent","goblin","minotaur","punker","rourke"};
		 enemies.clear();
		 List<Tile> tuile = carte.getEmptyTiles();
		 for (int i=0; i<max;i++) {
			 int index = r.nextInt(tuile.size());
			 Tile tile = tuile.remove(index);
			 String enemiesName = ennemyName[i];
			 Enemy enemy = new Enemy(enemiesName,this);
			 enemy.setPosition(tile.getRow(), tile.getColumn());
			 enemies.add(enemy);
			 System.out.println( enemy.getName() +" "+ enemy.getRow() + " " + enemy.getColumn());
		 }
		 for(Enemy enemy : enemies) {
			 interJeu.afficherPerso(enemy);
			 enemy.animate();
		 }
	 }
	 public void deplacer(AbstractCharacter perso, String direction) {
		 int row = perso.getRow();
		 int column = perso.getColumn();
		 int newRow = row;
		 int newColumn = column;
		 switch(direction) {
		 case "UP" -> newRow--; 
		 case "DOWN" -> newRow++; 
		 case "LEFT" -> newColumn--; 
		 case "RIGHT" -> newColumn++;
		 }
		 if(newRow > 0 && newRow < carte.getHeight() && newColumn > 0 && newColumn < carte.getWidth() && carte.get(newRow, newColumn).isEmpty()) {
			perso.setPosition(newRow, newColumn);
				controller.mettreAJour(perso, row, column);
				controller.afficherPerso(perso);
			}
		 }
	    
}
