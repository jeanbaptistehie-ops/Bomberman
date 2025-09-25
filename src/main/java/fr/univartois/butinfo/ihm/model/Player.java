package fr.univartois.butinfo.ihm.model;

import java.util.ArrayList;
import java.util.List;

public class Player extends AbstractCharacter {

	private int nbBombes = 20;
	private List<Bomb> bombes = new ArrayList<>();
	private enum typeBombe {}
	
	public int getNbBombes() {
		return nbBombes; 
	}
	
    /**
     * Construit un nouveau Player.
     */
    public Player(BombermanFacade facade) {
        super(3, facade);
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractCharacter#getName()
     */
    @Override
    public String getName() {
        return "guy";
    }

}
