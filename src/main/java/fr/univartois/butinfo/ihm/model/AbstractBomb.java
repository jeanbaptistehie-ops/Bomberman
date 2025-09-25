package fr.univartois.butinfo.ihm.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

/**
 * La classe AbstractBomb est la classe parente de toutes les bombes que le joueur peut
 * déposer sur la map.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public abstract class AbstractBomb {

    /**
     * La façade gérant la partie en cours.
     */
    protected BombermanFacade game;

    /**
     * La ligne de la map où cette bombe a été déposée.
     */
    protected int row;

    /**
     * La colonne de la map où cette bombe a été déposée.
     */
    protected int column;

    /**
     * La propriété qui indique si cette bombe a explosé ou non.
     */
    protected BooleanProperty exploded = new SimpleBooleanProperty(false);
    
    /**
     * Crée une nouvelle instance de AbstractBomb.
     *
     * @param game La façade gérant la partie en cours.
     */
    protected AbstractBomb(BombermanFacade game) {
        this.game = game;
    }

    /**
     * Modifie la position où cette bombe a été déposée.
     *
     * @param row La ligne de la map où cette bombe a été déposée.
     * @param column La colonne de la map où cette bombe a été déposée.
     */
    public void setPosition(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Donne le nom de cette bombe.
     *
     * @return Le nom de cette bombe.
     */
    public abstract String getName();

    /**
     * Donne la description de cette bombe.
     *
     * @return La description de cette bombe.
     */
    public abstract String getDescription();

    /**
     * Donne le délai entre le moment où cette bombe est posée et le moment où elle
     * explose (en secondes).
     *
     * @return Le délai avant l'explosion de cette bombe.
     */
    public abstract int getDelay();

    /**
     * Fait exploser cette bombe, ce qui provoque une explosion sur les tuiles voisines.
     */
    public abstract void explode();

    /**
     * Donne la propriété qui indique si cette bombe a explosé ou non.
     *
     * @return La propriété qui indique si cette bombe a explosé ou non.
     */
    public BooleanProperty explodedProperty() {
        return exploded;
    }

    /*
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return getName();
    }

}
