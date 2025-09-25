package fr.univartois.butinfo.ihm.model;

public class Bomb extends AbstractBomb {

    /**
     * Crée une nouvelle instance de Bomb.
     *
     * @param game La façade gérant la partie en cours.
     */
    protected Bomb(BombermanFacade game) {
        super(game);
    }

  
    @Override
    public String getName() {
        return "bomb";
    }


    @Override
    public String getDescription() {
        return "Cette bombe fait exploser le contenu des tuiles environnantes.";
    }


    @Override
    public int getDelay() {
        return 3;
    }

 
    @Override
    public void explode() {
        exploded.set(true);
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // game.explode(row + i, column + j);
            }
        }
    }

}
