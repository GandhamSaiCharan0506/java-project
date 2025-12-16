package mainapp;
import com.klu.vglt.service.MatchService;
import com.klu.vglt.strategy.*;
import java.util.Scanner;
public class MainApp {

    public static void main(String[] args) {

    	   MatchService service = new MatchService(new Elopolicy());
           Scanner scanner = new Scanner(System.in);

           while (true) {
               System.out.println("\n===== GAME LEADERBOARD & STATS =====");
               System.out.println("1. Load Players");
               System.out.println("2. Load Matches");
               System.out.println("3. Process Matches");
               System.out.println("4. Export Leaderboard");
               System.out.println("5. Exit");
               System.out.print("Enter choice: ");

               int choice = scanner.nextInt();

               try {
                   switch (choice) {
                       case 1:
                           service.loadPlayers("players.csv");
                           break;

                       case 2:
                           service.loadMatches("matches.csv");
                           break;

                       case 3:
                           service.processMatches();
                           break;

                       case 4:
                           service.saveLeaderboard("leaderboard.csv");
                           break;

                       case 5:
                           System.out.println("Exiting application...");
                           scanner.close();
                           return;

                       default:
                           System.out.println("Invalid choice. Please enter 1–5.");
                   }
               } catch (Exception e) {
                   System.out.println("ERROR: " + e.getMessage());
               }
           }
    }

}
