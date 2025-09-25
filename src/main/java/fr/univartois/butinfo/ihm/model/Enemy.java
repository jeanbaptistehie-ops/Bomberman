package fr.univartois.butinfo.ihm.model;

import java.util.Random;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class Enemy extends AbstractCharacter {
	Random r = new Random();
	private Timeline timeline;
    /**
     * Le nom de ce personnage.
     */
    private final String name;

    /**
     * Construit un nouvel Enemy.
     *
     * @param name Le nom du personnage.
     */
    public Enemy(String name, BombermanFacade facade) {
        super(1,facade);
        this.name = name;
        this.facade = facade;
    }
    public void deplacement() {
    	int direction = r.nextInt(4);
    	switch (direction) {
        case 0:
            getFacade().deplacer(this, "UP");
            break;
        case 1:
            getFacade().deplacer(this, "DOWN");
            break;
        case 2:
            getFacade().deplacer(this, "LEFT");
            break;
        case 3:
            getFacade().deplacer(this, "RIGHT");
            break;
    	}
    }
    public void animate() {
 
        this.timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> deplacement()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
    }


    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractCharacter#getName()
     */
    @Override
    public String getName() {
        return name;
    }

}
