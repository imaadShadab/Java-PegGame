package peggame;

public class Move {
    Location from;
    Location to;

    public Move(Location from, Location to) {
        this.from = from;
        this.to = to;
    }

    public Location getFrom() {
        return from;
    }

    public Location getTo() {
        return to;
    }

    public String toString() {
        return from + " to " + to;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Move)) {
            return false;
        }

        Move other = (Move) obj;
        return from.equals(other.from) && to.equals(other.to);
    }
}
