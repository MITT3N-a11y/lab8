package by.iba.model;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String facultyName;
    private List<Group> groups = new ArrayList<>();

    public Faculty(String facultyName) {
        this.facultyName = facultyName;
    }

    public String getFacultyName() { return facultyName; }
    public List<Group> getGroups() { return groups; }

    public void addGroup(Group group) { groups.add(group); }
}