package by.iba.servlet;

import by.iba.model.DatabaseService;
import by.iba.model.ListService;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet(name = "LabServlet", urlPatterns = "/LabServlet")
public class LabServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("group", DatabaseService.getAllPersons());
        request.setAttribute("availableLabs", ListService.getAvailableLabs());
        request.getRequestDispatcher("/WEB-INF/views/labs.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String studentName = request.getParameter("studentName");
        String[] selectedLabs = request.getParameterValues("labs");

        if (studentName == null || studentName.isEmpty()) {
            request.setAttribute("errorMessage", "Выберите студента!");
        } else if (selectedLabs == null || selectedLabs.length == 0) {
            request.setAttribute("errorMessage", "Выберите хотя бы одну лабораторную!");
        } else {
            List<String> labs = Arrays.asList(selectedLabs);
            DatabaseService.assignLabsToPerson(studentName, labs);
            request.setAttribute("successMessage", "Лабораторные назначены студенту " + studentName + "!");
        }

        request.setAttribute("group", DatabaseService.getAllPersons());
        request.setAttribute("availableLabs", ListService.getAvailableLabs());
        request.getRequestDispatcher("/WEB-INF/views/labs.jsp").forward(request, response);
    }
}