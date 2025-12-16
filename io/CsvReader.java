package com.klu.vglt.io;
import com.klu.vglt.model.Player;
import com.klu.vglt.model.Match;
import java.io.*;
import java.util.ArrayList;

public class CsvReader {
	 public ArrayList<Player> readPlayers(String file) throws Exception {
	        ArrayList<Player> players = new ArrayList<>();
	        BufferedReader br = new BufferedReader(new FileReader(file));
	        br.readLine();

	        String line;
	        while ((line = br.readLine()) != null) {
	            String[] p = line.split(",");
	            players.add(new Player(p[0], p[1], Double.parseDouble(p[2])));
	        }
	        br.close();
	        return players;
	    }

	    public ArrayList<Match> readMatches(String file) throws Exception {
	        ArrayList<Match> matches = new ArrayList<>();
	        BufferedReader br = new BufferedReader(new FileReader(file));
	        br.readLine();

	        String line;
	        while ((line = br.readLine()) != null) {
	            String[] m = line.split(",");
	            matches.add(new Match(m[0], m[1], m[2],
	                    Integer.parseInt(m[3]), Integer.parseInt(m[4]), m[5]));
	        }
	        br.close();
	        return matches;
	    }
}
