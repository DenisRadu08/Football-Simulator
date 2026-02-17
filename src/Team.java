import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name, stadium;
    private int stadiumCapacity;
    private ArrayList<Player> players;

    public Team(String name, String stadium, int stadiumCapacity)
    {
        this.name = name;
        this.stadium = stadium;
        this.stadiumCapacity = stadiumCapacity;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player player)
    {
        this.players.add(player);
    }

    public int calculateTeamStrength()
    {
        int totalSkill=0;
        for(Player player : players)
        {
            totalSkill+=player.calculateSkillLevel();
        }

        if(totalSkill==0)
            return 0;
        else
            return totalSkill/players.size();
    }

    public List<Player> getPlayersByPosition(Position position)
    {
        return this.players.stream()
                .filter(player -> player.getPosition() == position)
                .toList();
    }

    //getters and setters
    public String getName() {
        return name;
    }

    public String getStadium() {
        return stadium;
    }

    public int getStadiumCapacity() {
        return stadiumCapacity;
    }

    public List<Player> getPlayers() {
        return players;
    }

}
