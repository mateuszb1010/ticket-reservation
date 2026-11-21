package cinema.model;

public class Client {
    private String name;
    private String email;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return this.name + ", " + this.email;
    }

}
