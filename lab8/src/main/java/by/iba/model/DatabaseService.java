package by.iba.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseService {

    private static final String URL = "jdbc:mysql://localhost:3306/lab8?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "246800";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ===== PERSONS =====

    public static List<Person> getAllPersons() {
        List<Person> list = new ArrayList<>();
        String sql = "SELECT * FROM persons";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Person p = new Person(
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                );
                p.setId(rs.getInt("id"));
                p.setLabs(getLabsForPerson(rs.getInt("id")));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addPerson(Person person) {
        String sql = "INSERT INTO persons (name, phone, email) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, person.getName());
            stmt.setString(2, person.getPhone());
            stmt.setString(3, person.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== LABS =====

    public static List<String> getLabsForPerson(int personId) {
        List<String> labs = new ArrayList<>();
        String sql = "SELECT lab_name FROM labs WHERE person_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, personId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                labs.add(rs.getString("lab_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return labs;
    }

    public static void assignLabsToPerson(String personName, List<String> labs) {
        String findSql = "SELECT id FROM persons WHERE name = ?";
        try (Connection conn = getConnection();
             PreparedStatement findStmt = conn.prepareStatement(findSql)) {
            findStmt.setString(1, personName);
            ResultSet rs = findStmt.executeQuery();
            if (rs.next()) {
                int personId = rs.getInt("id");

                // Удаляем старые лабораторные
                String deleteSql = "DELETE FROM labs WHERE person_id = ?";
                PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
                deleteStmt.setInt(1, personId);
                deleteStmt.executeUpdate();

                // Добавляем новые
                String insertSql = "INSERT INTO labs (person_id, lab_name) VALUES (?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                for (String lab : labs) {
                    insertStmt.setInt(1, personId);
                    insertStmt.setString(2, lab);
                    insertStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== FACULTY GROUPS =====

    public static Faculty getFaculty() {
        Faculty faculty = new Faculty("Факультет информатики");
        String sql = "SELECT * FROM faculty_groups";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Group group = new Group(rs.getString("group_name"));
                group.setId(rs.getInt("id"));
                group.setStudents(getStudentsForGroup(rs.getInt("id")));
                faculty.addGroup(group);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return faculty;
    }

    public static void addGroup(Group group) {
        String sql = "INSERT INTO faculty_groups (group_name) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, group.getGroupName());
            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                int groupId = keys.getInt(1);
                // Добавляем студентов группы
                String insertStudent = "INSERT INTO group_students (group_id, person_id) VALUES (?, ?)";
                PreparedStatement studentStmt = conn.prepareStatement(insertStudent);
                for (Person p : group.getStudents()) {
                    studentStmt.setInt(1, groupId);
                    studentStmt.setInt(2, p.getId());
                    studentStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Person> getStudentsForGroup(int groupId) {
        List<Person> students = new ArrayList<>();
        String sql = "SELECT p.* FROM persons p JOIN group_students gs ON p.id = gs.person_id WHERE gs.group_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, groupId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Person p = new Person(
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                );
                p.setId(rs.getInt("id"));
                students.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
}