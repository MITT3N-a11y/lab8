package by.iba.servlet;

import by.iba.model.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "GroupListServlet", urlPatterns = "/GroupListServlet")
public class GroupListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("group", DatabaseService.getAllPersons());
        request.setAttribute("faculty", DatabaseService.getFaculty());
        request.getRequestDispatcher("/WEB-INF/views/welcome.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nname = request.getParameter("nname");
        String nphone = request.getParameter("nphone");
        String nemail = request.getParameter("nemail");

        if ("".equals(nname) || "".equals(nphone) || "".equals(nemail)) {
            request.setAttribute("errorMessage", "Заполните все поля!");
        } else {
            DatabaseService.addPerson(new Person(nname, nphone, nemail));
        }

        request.setAttribute("group", DatabaseService.getAllPersons());
        request.setAttribute("faculty", DatabaseService.getFaculty());
        request.getRequestDispatcher("/WEB-INF/views/welcome.jsp").forward(request, response);
    }
}