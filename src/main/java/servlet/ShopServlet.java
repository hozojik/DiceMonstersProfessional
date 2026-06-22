package servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.ItemMasterDAO;
import dao.PlayerDAO;
import dao.ShopDAO;
import model.ItemMaster;
import model.Player;

@WebServlet("/ShopServlet")
public class ShopServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // ショップ画面表示
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Player player = (Player) session.getAttribute("loginPlayer");

        if (player == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {
            ItemBoxDAO itemBoxDAO = new ItemBoxDAO();
            ItemMasterDAO itemMasterDAO = new ItemMasterDAO();
            ShopDAO shopDAO = new ShopDAO();

            String itemType = request.getParameter("itemType");
            String sort = request.getParameter("sort");

            List<ItemMaster> itemList;
            if ("price".equals(sort)) {
                itemList = itemMasterDAO.findAllOrderByPrice();
            } else if ("rarity".equals(sort)) {
                itemList = itemMasterDAO.findAllOrderByRarity();
            } else if (itemType == null || "all".equals(itemType)) {
                itemList = itemMasterDAO.findAll();
            } else {
                itemList = itemMasterDAO.findByType(itemType);
            }

            Map<Integer, Integer> priceMap = new HashMap<>();
            Map<Integer, Integer> amountMap = new HashMap<>();
            for (ItemMaster item : itemList) {
                priceMap.put(item.getItemID(), shopDAO.getPrice(item.getItemID()));
                amountMap.put(item.getItemID(), itemBoxDAO.getQuantity(player.getPlayerId(), item.getItemID()));
            }

            request.setAttribute("loginPlayer", player);
            request.setAttribute("itemType", itemType);
            request.setAttribute("itemList", itemList);
            request.setAttribute("priceMap", priceMap);
            request.setAttribute("amountMap", amountMap);
            request.setAttribute("ticketCount", itemBoxDAO.getGachaTicketCount(player.getPlayerId()));
            request.setAttribute("itemCount", itemBoxDAO.getTotalItemCount(player.getPlayerId()));

            request.getRequestDispatcher("/shop/shop.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute(
                    "error",
                    "ショップ情報の読み込みに失敗しました");

            request.getRequestDispatcher(
                    "/shop/shop.jsp")
                    .forward(
                            request,
                            response);
        }
    }

    // 購入処理
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Player player = (Player) session.getAttribute("loginPlayer");

        if (player == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {
            String itemIdStr = request.getParameter("itemId");
            String quantityStr = request.getParameter("quantity");

            // パラメータ空チェック
            if (itemIdStr == null || quantityStr == null || itemIdStr.isEmpty() || quantityStr.isEmpty()) {
                throw new IllegalArgumentException("不正なリクエストです");
            }

            int itemID = Integer.parseInt(itemIdStr);
            int quantity = Integer.parseInt(quantityStr);

            if (quantity <= 0 || quantity > 99) {
                session.setAttribute("error", "購入数は1～99個で入力してください");
                response.sendRedirect("ShopServlet");
                return;
            }

            // アイテム存在チェック
            ItemMaster item = new ItemMasterDAO().findById(itemID);
            if (item == null) {
                session.setAttribute("error", "存在しないアイテムです");
                response.sendRedirect("ShopServlet");
                return;
            }

            ShopDAO shopDAO = new ShopDAO();
            boolean result = shopDAO.buyItem(player.getPlayerId(), itemID, quantity);

            if (result) {
                PlayerDAO playerDAO = new PlayerDAO();
                Player latestPlayer = playerDAO.findById(player.getPlayerId());
                session.setAttribute("loginPlayer", latestPlayer);
            }

            request.setAttribute("result", result);
            request.setAttribute("totalPrice", shopDAO.getPrice(itemID) * quantity);
            request.setAttribute("item", item);
            request.setAttribute("quantity", quantity);
            request.setAttribute("currentAmount", new ItemBoxDAO().getQuantity(player.getPlayerId(), itemID));

            request.getRequestDispatcher("/shop/shopResult.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            session.setAttribute("error", "数値変換エラーが発生しました");
            response.sendRedirect("ShopServlet");
        } catch (IllegalArgumentException e) {
            session.setAttribute("error", e.getMessage());
            response.sendRedirect("ShopServlet");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "購入処理中にエラーが発生しました");
            response.sendRedirect("ShopServlet");
        }
    }
}