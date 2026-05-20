package by.iba.model;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private int id;
    private String name;
    private String phone;
    private String email;
    private List<String> labs = new ArrayList<>();

    public Person(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public Person(Person person) {
        this.id = person.id;
        this.name = person.name;
        this.phone = person.phone;
        this.email = person.email;
        this.labs = new ArrayList<>(person.labs);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public List<String> getLabs() { return labs; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setLabs(List<String> labs) { this.labs = labs; }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "'}";
    }
}