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

    private static final int PAGE_SIZE = 20;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player loginPlayer =
                (Player) session.getAttribute(
                        "loginPlayer");

        if (loginPlayer == null) {

            response.sendRedirect(
                    "LoginServlet");

            return;
        }

        int currentPage =
                getCurrentPage(
                        request);

        loadHistoryData(
                request,
                loginPlayer.getPlayerId(),
                currentPage);

        forward(
                request,
                response,
                "/gacha/gachaHistory.jsp");
    }

    private int getCurrentPage(
            HttpServletRequest request) {

        String pageParam =
                request.getParameter(
                        "page");

        try {

            if (pageParam != null) {

                int page =
                        Integer.parseInt(
                                pageParam);

                return Math.max(
                        page,
                        1);
            }

        } catch (NumberFormatException e) {

        }

        return 1;
    }

    private void loadHistoryData(
            HttpServletRequest request,
            int playerId,
            int currentPage) {

        GachaHistoryDAO historyDAO =
                new GachaHistoryDAO();

        int offset =
                (currentPage - 1)
                * PAGE_SIZE;

        int totalCount =
                historyDAO.getCount(
                        playerId);

        int totalPage =
                (int) Math.ceil(
                        (double) totalCount
                        / PAGE_SIZE);

        List<GachaHistory> historyList =
                historyDAO.findByPlayerId(
                        playerId,
                        offset,
                        PAGE_SIZE);

        request.setAttribute(
                "historyList",
                historyList);

        request.setAttribute(
                "currentPage",
                currentPage);

        request.setAttribute(
                "totalPage",
                totalPage);
    }

    private void forward(
            HttpServletRequest request,
            HttpServletResponse response,
            String jspPath)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        jspPath);

        dispatcher.forward(
                request,
                response);
    }
}