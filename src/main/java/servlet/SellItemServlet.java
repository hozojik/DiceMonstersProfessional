package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.PlayerDAO;
import dao.ShopDAO;
import model.Player;

@WebServlet("/SellItemServlet")
public class SellItemServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        Player player = (Player) session.getAttribute("loginPlayer");

        if (player == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {
            int itemID = Integer.parseInt(request.getParameter("itemId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (quantity <= 0) {
                request.setAttribute("error", "数量は1以上で入力してください");
                request.getRequestDispatcher("/shop/sellResult.jsp").forward(request, response);
                return;
            }
            
            

            ShopDAO shopDAO = new ShopDAO();

            // アイテム存在チェック
            int sellPrice = shopDAO.getSellPrice(itemID);
            if (sellPrice <= 0) {
                request.setAttribute("error", "存在しないアイテムです");
                request.getRequestDispatcher("/shop/sellResult.jsp").forward(request, response);
                return;
            }

            // 売却処理
            boolean result = shopDAO.sellItem(player.getPlayerId(), itemID, quantity);
            int totalGold = sellPrice * quantity;

            request.setAttribute("totalGold", totalGold);
            request.setAttribute("result", result);
            request.setAttribute("quantity", quantity);

            if (result) {
                PlayerDAO playerDAO = new PlayerDAO();
                Player latestPlayer = playerDAO.findById(player.getPlayerId());
                session.setAttribute("loginPlayer", latestPlayer);
                request.setAttribute("currentGold", latestPlayer.getGold());
            }

        } catch (NumberFormatException e) {
            request.setAttribute("error", "入力値が不正です");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "システムエラーが発生しました");
        }

        request.getRequestDispatcher("/shop/sellResult.jsp").forward(request, response);
    }
}