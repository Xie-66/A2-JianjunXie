public class Staff {

    private int id;
    private String name;
    private int age;
    private String role;

    public Staff(int id, String name, int age, String role) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid staff id: " + id);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff name cannot be empty");
        }
        if (age < 18 || age > 75) {
            throw new IllegalArgumentException("Invalid staff age: " + age);
        }
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff role cannot be empty");
        }
        this.id = id;
        this.name = name;
        this.age = age;
        this.role = role;
    }

    public Staff(int id, String name, int age) {
        this(id, name, age, "Attendant");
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

    public String getRole() {
        return role;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Staff)) {
            return false;
        }
        Staff other = (Staff) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Staff[id=%d, name=%s, age=%d, role=%s]",
                id, name, age, role);
    }
}
