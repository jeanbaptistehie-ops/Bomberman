package fr.univartois.butinfo.ihm.model;

public interface InterfaceJeu {
		void initialise();
		void setFacade(BombermanFacade facade);
	    void mettreAJour(AbstractCharacter perso, int row, int column);
	    void afficherPerso(AbstractCharacter perso);
	
}
