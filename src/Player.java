
public abstract class Player
{
    private final String name;
    private int overallRating;
    private final Position position;

    public Player(String name, int overallRating, Position position)
    {
        this.name=name;
        this.overallRating=overallRating;
        this.position=position;
    }

    public abstract int calculateSkillLevel();
    public abstract int calculateSkillForPosition(Position p);

    public String getName()
    {
        return name;
    }

    public int getOverallRating()
    {
        return overallRating;
    }

    public Position getPosition()
    {
        return position;
    }

    public void setOverallRating(int overallRating)
    {
        this.overallRating=overallRating;
    }
}