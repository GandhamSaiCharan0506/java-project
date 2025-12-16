package com.klu.vglt.io;

import com.klu.vglt.model.Player;
import java.io.*;
import java.util.ArrayList;


public class Leaderboardwriter {

    public void write(ArrayList<Player> players, String file) throws Exception {
        FileWriter fw = new FileWriter(file);
        fw.write("Rank,PlayerId,Name,Rating,Wins,Losses\n");

        int rank = 1;
        for (Player p : players) {
            fw.write(rank + "," + p.getPlayerId() + "," + p.getName() + "," +
                    p.getRating() + "," +
                    p.getStats().getWins() + "," +
                    p.getStats().getLosses() + "\n");
            rank++;
        }
        fw.close();
    }

}
