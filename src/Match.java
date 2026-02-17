import java.util.*;
import javax.swing.JTextArea;

public class Match {
    private Team homeTeam, awayTeam;
    private int homeGoals, awayGoals;
    private Random random = new Random();
    private HashMap<String, Integer> matchReport=new HashMap<String, Integer>();
    private HashMap<String, Integer> goalReport=new HashMap<String, Integer>();
    private JTextArea gameLog;

    public Match(Team homeTeam, Team awayTeam, JTextArea gameLog)
    {
        this.homeTeam=homeTeam;
        this.awayTeam=awayTeam;
        this.gameLog=gameLog;
        this.homeGoals=0;
        this.awayGoals=0;
    }

    private void log(String message)
    {
        gameLog.append(message+"\n");
        gameLog.setCaretPosition(gameLog.getDocument().getLength()); //scroll automat
    }

    public void playMinute(int minute)
    {
        int homePower = homeTeam.calculateTeamStrength();
        int awayPower = awayTeam.calculateTeamStrength();
        int powerDifference=homePower - awayPower;
        int homeChance;
        int awayChance;
        if(powerDifference>0)
        {
            homeChance=10;
            awayChance=Math.max(10-powerDifference/2,2);
        }
        else
        {
            awayChance=9;
            homeChance=Math.max(10-Math.abs(powerDifference)/2,3);
        }

        int r1=random.nextInt(100);
        int r2=random.nextInt(100);

        if(r1<homeChance) {
            log("Minutul "+ minute + ": OCAZIE " + homeTeam.getName()+"!");
            matchReport.merge("Ocazii "+homeTeam.getName(),1,Integer::sum);
            if(goalChance(homeTeam,awayTeam)!=null)
            {
                homeGoals++;
                log("Scorul: "+homeTeam.getName()+" "+homeGoals+" - "+awayGoals+" "+awayTeam.getName()+"\n\n");
            }
        } else if(r2<awayChance) {
            log("Minutul "+ minute + ": OCAZIE " + awayTeam.getName()+"!");
            matchReport.merge("Ocazii "+awayTeam.getName(),1,Integer::sum);
            if(goalChance(awayTeam,homeTeam)!=null)
            {
                awayGoals++;
                log("Scorul: "+homeTeam.getName()+" "+homeGoals+" - "+awayGoals+" "+awayTeam.getName()+"\n\n");
            }
        }
    }

    private Player getRandomPlayerFromList(List<Player> players)
    {
        if(!players.isEmpty())
        {
            return players.get(random.nextInt(players.size()));
        }
        else
        {
            return null;
        }
    }

    private Player selectPlayerOrBackup(Team team, Position primary, Position secondary, Position tertiary)
    {
        List<Player> list= team.getPlayersByPosition(primary);
        Player p=getRandomPlayerFromList(list);

        if(p==null)
        {
            list= team.getPlayersByPosition(secondary);
            p=getRandomPlayerFromList(list);
        }

        if(p==null)
        {
            list= team.getPlayersByPosition(tertiary);
            p=getRandomPlayerFromList(list);
        }

        return p;
    }

    public Player goalChance(Team attackingTeam, Team defendingTeam)
    {
        Player attackingPlayer=null;
        Player defendingPlayer=null;

        int attacking=random.nextInt(100)+1;
        int defending=random.nextInt(100)+1;

        if(attacking<=60) {
            attackingPlayer=selectPlayerOrBackup(attackingTeam,Position.ATTACKER,Position.MIDFIELDER,Position.DEFENDER);
        }
        else if (attacking<=90) {
            attackingPlayer=selectPlayerOrBackup(attackingTeam,Position.MIDFIELDER,Position.ATTACKER,Position.DEFENDER);
        }
        else {
            attackingPlayer=selectPlayerOrBackup(attackingTeam,Position.DEFENDER,Position.ATTACKER,Position.MIDFIELDER);
        }

        if(defending<=60) {
            defendingPlayer=selectPlayerOrBackup(defendingTeam,Position.DEFENDER,Position.MIDFIELDER,Position.ATTACKER);
        }
        else if(defending<=90) {
            defendingPlayer=selectPlayerOrBackup(defendingTeam,Position.MIDFIELDER,Position.DEFENDER,Position.ATTACKER);
        }
        else {
            defendingPlayer=selectPlayerOrBackup(defendingTeam,Position.ATTACKER,Position.DEFENDER,Position.MIDFIELDER);
        }

        if (attackingPlayer==null || defendingPlayer==null)
        {
            log("Ocazie anulata: Nu s-au putut selecta jucatorii.");
            return null;
        }

        // FAZA 1: Duelul atacant vs aparator
        int attackingScore=attackingPlayer.calculateSkillForPosition(Position.ATTACKER)+random.nextInt(20);
        int defendingScore=defendingPlayer.calculateSkillForPosition(Position.DEFENDER)+random.nextInt(40);

        log("OCAZIE PENTRU "+attackingTeam.getName()+" Duel: "+attackingPlayer.getName()+" vs "+defendingPlayer.getName());

        if(defendingScore>=attackingScore)
        {
            log(defendingPlayer.getName()+" reuseste sa deposedeze atacantul!\n\n");
            return null;
        }

        matchReport.merge("Suturi "+attackingTeam.getName(),1,Integer::sum);
        log(attackingPlayer.getName()+ " trece de adversarul sau si ramane singur cu portarul...\n");

        // FAZA 2: Atacant vs Portar

        List<Player> gks = defendingTeam.getPlayersByPosition(Position.GOALKEEPER);
        if(gks.isEmpty())
        {
            log("\nGOOOOL! Poarta era goala!\n\n");
            return attackingPlayer;
        }
        Player goalkeeper = gks.get(0);

        int shotPower = attackingPlayer.calculateSkillForPosition(Position.ATTACKER)+random.nextInt(35);
        int gkSave = goalkeeper.calculateSkillLevel()+random.nextInt(20);

        if(shotPower>gkSave)
        {
            goalReport.merge(attackingPlayer.getName(),1,Integer::sum);
            log("\nGOOOOOL! " + attackingPlayer.getName()+"!!!!!\n");
            return attackingPlayer; // GOL MARCAT
        } else {
            log("\nAPARA Portarul!! Interventie incredibila a lui "+goalkeeper.getName()+"!!!!!\n\n");
            return null;
        }
    }


    //getters and setters
    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public int getHomeGoals() {
        return homeGoals;
    }

    public int getAwayGoals() {
        return awayGoals;
    }

    public HashMap<String,Integer> getMatchReport() {
        return matchReport;
    }

    public HashMap<String,Integer> getGoalReport() {
        return goalReport;
    }

    public void setHomeGoals(int homeGoals) {
        this.homeGoals = homeGoals;
    }

    public void setAwayGoals(int awayGoals) {
        this.awayGoals = awayGoals;
    }
}