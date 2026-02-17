public class Goalkeeper extends Player{

    private int reflexes, jumping, handling, diving, positioning;

    public Goalkeeper (String name, int overallRating, Position position, int reflexes, int jumping, int handling, int diving, int positioning)
    {
        super(name, overallRating, position);
        this.reflexes = reflexes;
        this.jumping = jumping;
        this.handling = handling;
        this.diving = diving;
        this.positioning = positioning;
    }

    public int calculateSkillLevel()
    {
        return (int)((this.getOverallRating()+reflexes+jumping+handling+diving+positioning)/6);
    }

    public int calculateSkillForPosition(Position p)
    {
        if(p == Position.GOALKEEPER)
        {
            return calculateSkillLevel();
        } else {
            return this.getOverallRating()/4;
        }
    }

    public int getReflexes() {
        return reflexes;
    }

    public int getJumping() {
        return jumping;
    }

    public int getHandling() {
        return handling;
    }

    public int getDiving() {
        return diving;
    }

    public int getPositioning() {
        return positioning;
    }
}
