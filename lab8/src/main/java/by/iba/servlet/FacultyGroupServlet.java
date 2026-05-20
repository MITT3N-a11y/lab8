package by.iba.servlet;

import by.iba.model.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "FacultyGroupServlet", urlPatterns = "/FacultyGroupServlet")
public class FacultyGroupServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("faculty", DatabaseService.getFaculty());
        request.setAttribute("allStudents", DatabaseService.getAllPersons());
        request.getRequestDispatcher("/WEB-INF/views/faculty.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String groupName = request.getParameter("groupName");

        if (groupName == null || groupName.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Введите название группы!");
        } else {
            Group newGroup = new Group(groupName.trim());

            String[] studentIds = request.getParameterValues("students");
            if (studentIds != null) {
                for (String idStr : studentIds) {
                    for (Person p : DatabaseService.getAllPersons()) {
                        if (String.valueOf(p.getId()).equals(idStr)) {
                            newGroup.addStudent(p);
                            break;
                        }
                    }
                }
            }
            DatabaseService.addGroup(newGroup);
            request.setAttribute("successMessage", "Группа «" + groupName + "» добавлена!");
        }

        request.setAttribute("faculty", DatabaseService.getFaculty());
        request.setAttribute("allStudents", DatabaseService.getAllPersons());
        request.getRequestDispatcher("/WEB-INF/views/faculty.jsp").forward(request, response);
    }
}