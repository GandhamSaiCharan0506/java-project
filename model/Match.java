package com.klu.vglt.model;
import com.klu.vglt.exception.*;
public class Match {

    private String matchId;
    private String playerA;
    private String playerB;
    private int scoreA;
    private int scoreB;
    private String date;

    public Match(String matchId, String playerA, String playerB,
                 int scoreA, int scoreB, String date) {
        this.matchId = matchId;
        this.playerA = playerA;
        this.playerB = playerB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
        this.date = date;
    }

    public boolean isValid() throws InvalidMatchDataException {
        if (playerA.equals(playerB))
            throw new InvalidMatchDataException("Same player in match");
        if (scoreA < 0 || scoreB < 0)
            throw new InvalidMatchDataException("Negative score");
        return true;
    }

    public String getMatchId() { return matchId; }
    public String getPlayerA() { return playerA; }
    public String getPlayerB() { return playerB; }
    public int getScoreA() { return scoreA; }
    public int getScoreB() { return scoreB; }
}
