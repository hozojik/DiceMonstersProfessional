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

import dao.ItemMarketDAO;
import model.ItemMarket;
import model.Player;

@WebServlet("/MyMarketServlet")
public class MyMarketServlet extends HttpServlet {
private static final long serialVersionUID = 1L;

protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session =
            request.getSession();

    Player loginPlayer =
            (Player)session.getAttribute(
                    "loginPlayer");

    if(loginPlayer == null) {

        response.sendRedirect(
                "LoginServlet");

        return;
    }

    ItemMarketDAO imd =
            new ItemMarketDAO();

    List<ItemMarket> marketList =
            imd.findMyMarket(
                    loginPlayer.getPlayerId());

    request.setAttribute(
            "marketList",
            marketList);

    RequestDispatcher dispatcher =
            request.getRequestDispatcher(
                    "trade/myMarket.jsp");

    dispatcher.forward(
            request,
            response);
}

protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    doGet(
            request,
            response);
}

}
