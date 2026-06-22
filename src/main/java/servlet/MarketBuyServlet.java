package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.ItemMarketDAO;
import dao.PlayerDAO;
import model.Item;
import model.ItemMarket;
import model.Player;

@WebServlet("/MarketBuyServlet")
public class MarketBuyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Player loginPlayer = (Player) session.getAttribute("loginPlayer");

        if (loginPlayer == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {
        	String itemTradeIdStr =
        	        request.getParameter(
        	                "itemTradeId");

        	if(itemTradeIdStr == null ||
        	   itemTradeIdStr.isEmpty()) {

        	    session.setAttribute(
        	            "error",
        	            "不正なリクエストです");

        	    response.sendRedirect(
        	            "MarketServlet");

        	    return;
        	}

        	int itemTradeId =
        	        Integer.parseInt(
        	                itemTradeIdStr);
            
            ItemMarketDAO imd = new ItemMarketDAO();
            ItemMarket market = imd.findById(itemTradeId);
            
            if (market == null) {
                session.setAttribute("error", "アイテム情報が存在しません");
                response.sendRedirect("MarketServlet");
                return;
            }

            ItemBoxDAO ibd = new ItemBoxDAO();
            Item item = ibd.findItemForTrade(market.getItemBoxId());
            
            if (item == null) {
                session.setAttribute("error", "アイテム情報が存在しません");
                response.sendRedirect("MarketServlet");
                return;
            }

            PlayerDAO pd = new PlayerDAO();
            int currentGold = pd.getGold(loginPlayer.getPlayerId());

            request.setAttribute("market", market);
            request.setAttribute("item", item);
            request.setAttribute("currentGold", currentGold);
            request.setAttribute("remainGold", currentGold - market.getPrice());

            request.getRequestDispatcher("trade/marketConfirm.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            session.setAttribute("error", "不正なリクエストです");
            response.sendRedirect("MarketServlet");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String button = request.getParameter("button");
        if ("戻る".equals(button)) {
            response.sendRedirect("MarketServlet");
            return;
        }

        HttpSession session = request.getSession();
        Player loginPlayer = (Player) session.getAttribute("loginPlayer");
        if (loginPlayer == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {
            int itemTradeId = Integer.parseInt(request.getParameter("itemTradeId"));
            ItemMarketDAO imd = new ItemMarketDAO();
            ItemMarket market = imd.findById(itemTradeId);

            if (market == null) {
                session.setAttribute("error", "アイテム情報が存在しません");
                response.sendRedirect("MarketServlet");
                return;
            }

            if (market.getSellerPlayerId() == loginPlayer.getPlayerId()) {
                session.setAttribute("error", "自分の出品は購入できません");
                response.sendRedirect("MarketServlet");
                return;
            }

            ItemBoxDAO ibd = new ItemBoxDAO();
            Item item = ibd.findItemForTrade(market.getItemBoxId());
            
            if (item == null) {
                session.setAttribute("error", "アイテム情報が存在しません");
                response.sendRedirect("MarketServlet");
                return;
            }

            PlayerDAO pd = new PlayerDAO();
            int currentGold = pd.getGold(loginPlayer.getPlayerId());
            if (currentGold < market.getPrice()) {
                request.setAttribute("error", "ゴールドが不足しています");
                request.setAttribute("market", market);
                request.setAttribute("item", item);
                request.getRequestDispatcher("trade/marketConfirm.jsp").forward(request, response);
                return;
            }

            boolean useGoldResult =
                    pd.useGold(
                            loginPlayer.getPlayerId(),
                            market.getPrice());

            if (!useGoldResult) {

                session.setAttribute(
                        "error",
                        "購入に失敗しました");

                response.sendRedirect(
                        "MarketServlet");

                return;
            }

            boolean addItemResult =
                    ibd.addItem(
                            loginPlayer.getPlayerId(),
                            item.getItemId(),
                            market.getItemAmount());

            if (!addItemResult) {

                session.setAttribute(
                        "error",
                        "アイテム付与に失敗しました");

                response.sendRedirect(
                        "MarketServlet");

                return;
            }

            boolean addGoldResult =
                    pd.addGold(
                            market.getSellerPlayerId(),
                            market.getPrice());

            if (!addGoldResult) {

                session.setAttribute(
                        "error",
                        "出品者への入金に失敗しました");

                response.sendRedirect(
                        "MarketServlet");

                return;
            }

            boolean deleteResult =
                    imd.deleteMarket(
                            itemTradeId);

            if (!deleteResult) {

                session.setAttribute(
                        "error",
                        "出品削除に失敗しました");

                response.sendRedirect(
                        "MarketServlet");

                return;
            }
            
            Player latestPlayer =
                    pd.findById(
                            loginPlayer.getPlayerId());

            session.setAttribute(
                    "loginPlayer",
                    latestPlayer);
           
            request.setAttribute("itemCount", ibd.getQuantity(loginPlayer.getPlayerId(), item.getItemId()));
            request.setAttribute("remainGold", pd.getGold(loginPlayer.getPlayerId()));
            request.setAttribute("item", item);
            request.setAttribute("market", market);

            request.getRequestDispatcher("trade/marketResult.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            session.setAttribute("error", "不正な操作が行われました");
            response.sendRedirect("MarketServlet");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "システムエラーが発生しました");
            response.sendRedirect("MarketServlet");
        }
    }
}