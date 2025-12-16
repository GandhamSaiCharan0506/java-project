package com.klu.vglt.model;

public class Player {

    private String playerId;
    private String name;
    private double rating;
    private Playerstats stats;

    public Player(String playerId, String name, double rating) {
        this.playerId = playerId;
        this.name = name;
        this.rating = rating;
        this.stats = new Playerstats();
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public Playerstats getStats() {
        return stats;
    }

    public void updateRating(double newRating) {
        this.rating = newRating;
    }

}
