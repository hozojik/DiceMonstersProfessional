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

import dao.MonsterTradeDAO;
import model.MonsterTrade;
import model.Player;

@WebServlet("/MyTradeServlet")
public class MyTradeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player loginPlayer =
                (Player) session.getAttribute(
                        "loginPlayer");

        if(loginPlayer == null) {

            response.sendRedirect(
                    "LoginServlet");

            return;
        }

        MonsterTradeDAO mtd =
                new MonsterTradeDAO();

        List<MonsterTrade> myTradeList =
                mtd.findMyTrade(
                        loginPlayer.getPlayerId());

        request.setAttribute(
                "myTradeList",
                myTradeList);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "trade/myTrade.jsp");

        dispatcher.forward(
                request,
                response);
    }
}