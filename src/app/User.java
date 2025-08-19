package app;

public class User {
    private final long id;
    private String name;
    private Address address;

    public User(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void setAddress(Address address) { this.address = address; }
    public Address getAddress() { return address; }

    @Override
    public String toString() {
        return "User id=" + id + ", name='" + name + "', address=" + (address != null ? address : "<немає>") + "}";
    }
}