package controller;

import dao.PlayerDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * PlayerServlet - Handles Add / Update / Delete operations for players.
 *
 * URL mapping: /PlayerServlet
 * Query param 'action': add | update | delete
 */
@WebServlet("/PlayerServlet")
public class PlayerServlet extends HttpServlet {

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

        String action   = request.getParameter("action");
        PlayerDAO dao   = new PlayerDAO();

        if ("add".equals(action)) {
            String name   = request.getParameter("name");
            String role   = request.getParameter("role");
            int    teamId = Integer.parseInt(request.getParameter("teamId"));
            dao.addPlayer(name, role, teamId);

        } else if ("update".equals(action)) {
            int    id     = Integer.parseInt(request.getParameter("id"));
            String name   = request.getParameter("name");
            String role   = request.getParameter("role");
            int    teamId = Integer.parseInt(request.getParameter("teamId"));
            dao.updatePlayer(id, name, role, teamId);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deletePlayer(id);
        }

        response.sendRedirect("pages/player.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
