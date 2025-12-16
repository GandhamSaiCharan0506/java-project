package com.klu.vglt.strategy;

import com.klu.vglt.model.Player;

public class Elopolicy implements Ratingpolicy {

    public void applyRating(Player winner, Player loser) {
        double w = winner.getRating();
        double l = loser.getRating();

        double expectedW = 1 / (1 + Math.pow(10, (l - w) / 400));
        double expectedL = 1 - expectedW;

        winner.updateRating(w + 20 * (1 - expectedW));
        loser.updateRating(l + 20 * (0 - expectedL));
    }

	
}
