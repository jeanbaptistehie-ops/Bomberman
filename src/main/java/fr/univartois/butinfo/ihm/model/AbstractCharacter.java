package fr.univartois.butinfo.ihm.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

/**
 * La classe AbstractCharacter est la classe parente des différents personnages pouvant se
 * déplacer dans le jeu du Bomberman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public abstract class AbstractCharacter {
	
	BombermanFacade facade;
	
	public BombermanFacade getFacade() {
		 return facade;
	 }
	
    /**
     * La ligne où se trouve ce personnage.
     */
    private IntegerProperty row = new SimpleIntegerProperty();;

    /**
     * La colonne où se trouve ce personnage.
     */
    private IntegerProperty column = new SimpleIntegerProperty();

    /**
     * Les points de vie restants pour ce personnage.
     */
    private int health;

    /**
     * Crée une nouvelle instace de AbstractCharacter.
     *
     * @param initialHealth Les points de vie initiaux du personnage.
     */
    protected AbstractCharacter(int initialHealth, BombermanFacade facade) {
        this.health = initialHealth;
        this.facade = facade;
    }

    /**
     * Donne le nom de ce personnage.
     *
     * @return Le nom de ce personnage.
     */
    public abstract String getName();

    /**
     * Donne la ligne où se trouve ce personnage.
     *
     * @return La ligne où se trouve ce personnage.
     */
    
    public IntegerProperty getRowProperty() {
        return this.row;
    }

    public int getRow() {
        return this.row.get();
    }

    public void setRow(int ligne) {
        // C'est la valeur contenue dans la propriété qui change.
        this.row.set(ligne);
    } 
    
    public IntegerProperty getColumnProperty() {
        return this.column;
    }
    /**
     * Donne la colonne où se trouve ce personnage.
     *
     * @return La colonne où se trouve ce personnage.
     */
    public int getColumn() {
        return this.column.get();
    }
    
    public void setColonne(int colonne) {
        // C'est la valeur contenue dans la propriété qui change.
        this.row.set(colonne);
    }


    /**
     * Modifie la position de ce personnage.
     *
     * @param i La ligne où se trouve maintenant ce personnage.
     * @param j La colonne où se trouve maintenant ce personnage.
     */
    public void setPosition(int row, int column) {
        this.row.set(row);
        this.column.set(column);
    }

    /**
     * Donne les points de vie restants pour ce personnage.
     *
     * @return Les points de vie restants pour ce personnage.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Augmente les points de vie de ce personnage.
     */
    public void incHealth() {
        health++;
    }

    /**
     * Diminue les points de vie de ce personnage.
     */
    public void decHealth() {
        decHealth();
    }

}
