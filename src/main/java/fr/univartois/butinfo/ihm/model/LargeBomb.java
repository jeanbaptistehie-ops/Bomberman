package fr.univartois.butinfo.ihm.model;

public class LargeBomb extends AbstractBomb {

    /**
     * Crée une nouvelle instance de LargeBomb.
     * 
     * @param game La façade gérant la partie en cours.
     */
    protected LargeBomb(BombermanFacade game) {
        super(game);
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getName()
     */
    @Override
    public String getName() {
        return "large-bomb";
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getDescription()
     */
    @Override
    public String getDescription() {
        return "Cette bombe fait exploser le contenu des tuiles environnantes situées à deux tuiles de distance.";
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#getDelay()
     */
    @Override
    public int getDelay() {
        return 5;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractBomb#explode()
     */
    @Override
    public void explode() {
        exploded.set(true);
        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {
                // game.explode(row + i, column + j);
            }
        }
    }

}
