package controller;

import dao.TeamDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * TeamServlet - Handles Add / Update / Delete operations for teams.
 *
 * URL mapping: /TeamServlet
 * Query param 'action': add | update | delete
 */
@WebServlet("/TeamServlet")
public class TeamServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Session guard
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        TeamDAO dao   = new TeamDAO();

        if ("add".equals(action)) {
            String name  = request.getParameter("name");
            String coach = request.getParameter("coach");
            String owner = request.getParameter("owner");
            dao.addTeam(name, coach, owner);

        } else if ("update".equals(action)) {
            int    id    = Integer.parseInt(request.getParameter("id"));
            String name  = request.getParameter("name");
            String coach = request.getParameter("coach");
            String owner = request.getParameter("owner");
            dao.updateTeam(id, name, coach, owner);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteTeam(id);
        }

        response.sendRedirect("pages/team.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        // Allow GET for delete via link
        doPost(request, response);
    }
}
