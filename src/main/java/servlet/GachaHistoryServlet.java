package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.GachaHistoryDAO;
import model.GachaHistory;
import model.Player;

@WebServlet("/GachaHistoryServlet")
public class GachaHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player player =
                (Player) session.getAttribute(
                        "loginPlayer");

        if (player == null) {

            response.sendRedirect(
                    "LoginServlet");

            return;
        }

        int playerID =
                player.getPlayerId();

        GachaHistoryDAO historyDAO =
                new GachaHistoryDAO();

        int page = 1;

        String pageStr =
                request.getParameter(
                        "page");

        try {

            if (pageStr != null) {

                page =
                        Integer.parseInt(
                                pageStr);
            }

        } catch (NumberFormatException e) {

            page = 1;
        }

        int limit = 20;

        int offset =
                (page - 1) * limit;

        int totalCount =
                historyDAO.getCount(
                        playerID);

        int totalPage =
                (int) Math.ceil(
                        (double) totalCount
                        / limit);

        List<GachaHistory> historyList =
                historyDAO.findByPlayerId(
                        playerID,
                        offset,
                        limit);

        request.setAttribute(
                "historyList",
                historyList);

        request.setAttribute(
                "currentPage",
                page);

        request.setAttribute(
                "totalPage",
                totalPage);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "/gacha/gachaHistory.jsp");

        dispatcher.forward(
                request,
                response);
    }
}