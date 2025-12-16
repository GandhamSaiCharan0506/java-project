package com.klu.vglt.model;

public class Playerstats {

    private int games;
    private int wins;
    private int losses;
    private int kills;
    private int deaths;

    public void PlayerStats() {
        games = wins = losses = kills = deaths = 0;
    }

    public void recordWin(int k, int d) {
        games++;
        wins++;
        kills += k;
        deaths += d;
    }

    public void recordLoss(int k, int d) {
        games++;
        losses++;
        kills += k;
        deaths += d;
    }

    public double getKDRatio() {
        if (deaths == 0) return kills;
        return (double) kills / deaths;
    }

    public int getWins() { return wins; }
    public int getLosses() { return losses; }
    public int getKills() { return kills; }
    public int getDeaths() { return deaths; }

}
