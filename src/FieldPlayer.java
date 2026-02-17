public class FieldPlayer extends Player {
    private int pace, shooting, passing, dribbling, defending, physical;

    public FieldPlayer(String name, int overallRating, Position position,int pace, int shooting, int passing, int dribbling, int defending, int physical) {
        super(name,overallRating, position);
        this.pace = pace;
        this.shooting=shooting;
        this.passing=passing;
        this.dribbling=dribbling;
        this.defending=defending;
        this.physical=physical;
    }


    public int calculateSkillForPosition(Position p)
    {
        return switch (p) {
            case GOALKEEPER ->
                    (int) (0.3 * getOverallRating() + 0.5 * physical );
            case DEFENDER ->
                    (int) ((getOverallRating() + 0.5 * pace + 0.1 * shooting + 0.5 * passing + 0.15 * dribbling + defending + 0.75 * physical) / 4);
            case MIDFIELDER ->
                    (int) ((getOverallRating() + 0.5 * pace + 0.5 * shooting + passing + 0.5 * dribbling + 0.25 * defending + 0.25 * physical) / 4);
            case ATTACKER ->
                    (int) ((getOverallRating() + 0.5 * pace + shooting + 0.5 * passing + 0.75 * dribbling + 0.1 * defending + 0.15 * physical) / 4);
        };
    }

    public int calculateSkillLevel()
    {
        return calculateSkillForPosition(this.getPosition());
    }
}
