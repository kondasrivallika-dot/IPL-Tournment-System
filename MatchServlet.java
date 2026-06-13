package controller;

import dao.MatchDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * MatchServlet - Handles Add / Delete operations for match records.
 * Points are automatically updated in MatchDAO when a match is added.
 *
 * URL mapping: /MatchServlet
 */
@WebServlet("/MatchServlet")
public class MatchServlet extends HttpServlet {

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

        String action  = request.getParameter("action");
        MatchDAO dao   = new MatchDAO();

        if ("add".equals(action)) {
            String team1     = request.getParameter("team1");
            String team2     = request.getParameter("team2");
            String winner    = request.getParameter("winner");
            String matchDate = request.getParameter("matchDate");
            String venue     = request.getParameter("venue");
            dao.addMatch(team1, team2, winner, matchDate, venue);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteMatch(id);
        }

        response.sendRedirect("pages/match.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
