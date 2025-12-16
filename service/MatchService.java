package com.klu.vglt.service;
import com.klu.vglt.io.*;
import com.klu.vglt.model.Match;
import com.klu.vglt.model.Player;
import com.klu.vglt.strategy.*;
import com.klu.vglt.exception.InvalidMatchDataException;
import com.klu.vglt.exception.UnknownPlayerException;

import java.util.ArrayList;
public class MatchService {
	private ArrayList<Player> players = new ArrayList<>();
    private ArrayList<Match> matches = new ArrayList<>();
    private com.klu.vglt.strategy.Ratingpolicy ratingPolicy;
	private Object Ratingpolicy;

    public MatchService(Ratingpolicy ratingPolicy) {
        this.Ratingpolicy = Ratingpolicy;
    }

    // 1. Load players from CSV
    public void loadPlayers(String filePath) throws Exception {
        CsvReader reader = new CsvReader();
        players = reader.readPlayers(filePath);

        System.out.println("\n--- PLAYERS LOADED FROM FILE ---");
        for (Player p : players) {
            System.out.println(
                p.getPlayerId() + " | " +
                p.getName() + " | Rating: " +
                p.getRating()
            );
        }
    }

    // 2. Load matches from CSV
    public void loadMatches(String filePath) throws Exception {
        CsvReader reader = new CsvReader();
        matches = reader.readMatches(filePath);

        System.out.println("\n--- MATCHES LOADED FROM FILE ---");
        for (Match m : matches) {
            System.out.println(
                m.getMatchId() + " : " +
                m.getPlayerA() + " vs " +
                m.getPlayerB() + " | Score " +
                m.getScoreA() + "-" +
                m.getScoreB()
            );
        }
    }

    // Find player by ID
    private Player findPlayer(String playerId) throws UnknownPlayerException {
        for (Player p : players) {
            if (p.getPlayerId().equals(playerId)) {
                return p;
            }
        }
        throw new UnknownPlayerException("Player not found: " + playerId);
    }

    // 3. Process all matches
    public void processMatches() {
        System.out.println("\n--- PROCESSING MATCHES ---");

        for (Match m : matches) {
            try {
                m.isValid();

                Player a = findPlayer(m.getPlayerA());
                Player b = findPlayer(m.getPlayerB());

                if (m.getScoreA() > m.getScoreB()) {
                    a.getStats().recordWin(m.getScoreA(), m.getScoreB());
                    b.getStats().recordLoss(m.getScoreB(), m.getScoreA());
                    com.klu.vglt.strategy.Ratingpolicy.applyRating(a, b);

                    System.out.println(
                        "Winner: " + a.getName() +
                        " | Loser: " + b.getName()
                    );
                } else {
                    b.getStats().recordWin(m.getScoreB(), m.getScoreA());
                    a.getStats().recordLoss(m.getScoreA(), m.getScoreB());
                    com.klu.vglt.strategy.Ratingpolicy.applyRating(b, a);

                    System.out.println(
                        "Winner: " + b.getName() +
                        " | Loser: " + a.getName()
                    );
                }

            } catch (InvalidMatchDataException | UnknownPlayerException e) {
                System.out.println(
                    "Match " + m.getMatchId() +
                    " failed: " + e.getMessage()
                );
            }
        }

        // Show updated player stats
        System.out.println("\n--- UPDATED PLAYER STATS ---");
        for (Player p : players) {
            System.out.println(
                p.getName() +
                " | Rating: " + p.getRating() +
                " | Wins: " + p.getStats().getWins() +
                " | Losses: " + p.getStats().getLosses()
            );
        }
    }

    // 4. Save and display leaderboard
    public void saveLeaderboard(String filePath) throws Exception {

        // Bubble sort by rating (descending)
        for (int i = 0; i < players.size() - 1; i++) {
            for (int j = 0; j < players.size() - i - 1; j++) {
                if (players.get(j).getRating() < players.get(j + 1).getRating()) {
                    Player temp = players.get(j);
                    players.set(j, players.get(j + 1));
                    players.set(j + 1, temp);
                }
            }
        }

        // Print leader board in console
        System.out.println("\n--- LEADERBOARD ---");
        int rank = 1;
        for (Player p : players) {
            System.out.println(
                rank + ". " +
                p.getName() +
                " | Rating: " + p.getRating() +
                " | Wins: " + p.getStats().getWins()
            );
            rank++;
        }

        // Save to CSV file
        Leaderboardwriter writer = new Leaderboardwriter();
        writer.write(players, filePath);

        System.out.println("\nLeaderboard saved to file: " + filePath);
}
}
