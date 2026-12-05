public class Visitor implements Comparable<Visitor> {

    private int id;
    private String name;
    private int age;
    private String ticketType;

    public Visitor(int id, String name, int age, String ticketType) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid visitor id: " + id);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Visitor name cannot be empty");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Invalid visitor age: " + age);
        }
        if (ticketType == null || ticketType.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket type cannot be empty");
        }
        this.id = id;
        this.name = name;
        this.age = age;
        this.ticketType = ticketType;
    }

    public Visitor(int id, String name, int age) {
        this(id, name, age, "STANDARD");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getTicketType() {
        return ticketType;
    }

    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.age, other.age);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Visitor)) {
            return false;
        }
        Visitor other = (Visitor) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Visitor[id=%d, name=%s, age=%d, ticket=%s]",
                id, name, age, ticketType);
    }
}
