package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.ItemMarketDAO;
import model.Item;
import model.ItemBox;
import model.Player;

@WebServlet("/MarketCreateServlet")
public class MarketCreateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Player loginPlayer = (Player) session.getAttribute("loginPlayer");

        if (loginPlayer == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        ItemBoxDAO ibd = new ItemBoxDAO();
        List<ItemBox> itemList = ibd.findByPlayerId(loginPlayer.getPlayerId());
        request.setAttribute("itemList", itemList);
        request.getRequestDispatcher("trade/marketCreate.jsp").forward(request, response);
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

        ItemBoxDAO ibd = new ItemBoxDAO();
        try {
            // パラメータ取得
            int itemBoxId = Integer.parseInt(request.getParameter("itemBoxId"));
            int price = Integer.parseInt(request.getParameter("price"));
            int itemAmount = Integer.parseInt(request.getParameter("itemAmount"));

            // バリデーション
            if (price <= 0 || itemAmount <= 0) {
                request.setAttribute("error", "価格と数量は1以上で入力してください");
            } else {
                // アイテムの存在チェック
            	Item item = ibd.findItemForTrade(itemBoxId);

            	if(item == null) {

            	    request.setAttribute(
            	            "error",
            	            "存在しないアイテムです");

            	} else if(item.getPlayerId() !=
            	          loginPlayer.getPlayerId()) {

            	    request.setAttribute(
            	            "error",
            	            "不正な操作です");

            	} else {
                    int ownCount = ibd.getQuantity(loginPlayer.getPlayerId(), item.getItemId());

                    if (itemAmount > ownCount) {
                        request.setAttribute("error", "所持数を超えて出品できません");
                    } else {
                        // 正常系：DB更新処理
                    	boolean useItemResult =
                    	        ibd.useItem(
                    	                loginPlayer.getPlayerId(),
                    	                item.getItemId(),
                    	                itemAmount);

                    	if(!useItemResult) {

                    	    request.setAttribute(
                    	            "error",
                    	            "アイテム消費に失敗しました");

                    	} else {

                    	    ItemMarketDAO imd =
                    	            new ItemMarketDAO();

                    	    boolean createResult =
                    	            imd.createMarket(
                    	                    itemBoxId,
                    	                    price,
                    	                    itemAmount,
                    	                    loginPlayer.getPlayerId());

                    	    if(!createResult) {

                    	        ibd.addItem(
                    	                loginPlayer.getPlayerId(),
                    	                item.getItemId(),
                    	                itemAmount);

                    	        request.setAttribute(
                    	                "error",
                    	                "出品登録に失敗しました");
                    	    } else {

                    	        response.sendRedirect(
                    	                "MarketServlet");

                    	        return;
                    	    }
                    	}
                    }
                }
            }
        } catch (NumberFormatException e) {
            // 数値変換エラー時の処理
            request.setAttribute("error", "入力値が不正です");
        } catch (Exception e) {
            // その他の予期せぬエラー
            e.printStackTrace();
            request.setAttribute("error", "システムエラーが発生しました");
        }

        // エラー発生時はフォワードして再表示
        List<ItemBox> itemList = ibd.findByPlayerId(loginPlayer.getPlayerId());
        request.setAttribute("itemList", itemList);
        request.getRequestDispatcher("trade/marketCreate.jsp").forward(request, response);
    }
}