package com.klu.vglt.strategy;

import com.klu.vglt.model.Player;

public class Simplewinpolicy implements Ratingpolicy{

    public void applyRating(Player winner, Player loser) {
        winner.updateRating(winner.getRating() + 10);
        loser.updateRating(loser.getRating() - 5);
    }

	

}
