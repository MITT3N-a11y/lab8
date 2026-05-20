package by.iba.model;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private int id;
    private String groupName;
    private List<Person> students = new ArrayList<>();

    public Group(String groupName) {
        this.groupName = groupName;
    }

    public int getId() { return id; }
    public String getGroupName() { return groupName; }
    public List<Person> getStudents() { return students; }

    public void setId(int id) { this.id = id; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public void setStudents(List<Person> students) { this.students = students; }

    public void addStudent(Person person) { students.add(person); }
}