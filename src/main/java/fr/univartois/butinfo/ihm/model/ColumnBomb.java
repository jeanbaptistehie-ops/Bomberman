package fr.univartois.butinfo.ihm.model;

public class ColumnBomb extends AbstractBomb {

    /**
     * Crée une nouvelle instance de ColumnBomb.
     * 
     * @param game La façade gérant la partie en cours.
     */
    protected ColumnBomb(BombermanFacade game) {
        super(game);
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getName()
     */
    @Override
    public String getName() {
        return "column-bomb";
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getDescription()
     */
    @Override
    public String getDescription() {
        return "Cette bombe fait exploser le contenu des tuiles voisines situées sur la même colonne.";
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getDelay()
     */
    @Override
    public int getDelay() {
        return 2;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#explode()
     */
    @Override
    public void explode() {
        exploded.set(true);
        for (int i = -1; i <= 1; i++) {
            // game.explode(row + i, column);
        }
    }

}
