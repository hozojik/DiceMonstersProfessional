package servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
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

    private static final String LOGIN_PLAYER =
            "loginPlayer";

    private static final String LOGIN_SERVLET =
            "LoginServlet";

    private static final String SHOP_JSP =
            "/shop/shop.jsp";

    private static final String SHOP_RESULT_JSP =
            "/shop/shopResult.jsp";

    private static final int MAX_PURCHASE_QUANTITY =
            99;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Player loginPlayer =
                getLoginPlayer(request);

        if (loginPlayer == null) {

            response.sendRedirect(
                    LOGIN_SERVLET);

            return;
        }

        try {

            loadShopData(
                    request,
                    loginPlayer);

            forward(
                    request,
                    response,
                    SHOP_JSP);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "ショップ情報の読み込みに失敗しました");

            forward(
                    request,
                    response,
                    SHOP_JSP);
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Player loginPlayer =
                getLoginPlayer(request);

        if (loginPlayer == null) {

            response.sendRedirect(
                    LOGIN_SERVLET);

            return;
        }

        HttpSession session =
                request.getSession();

        try {

            int itemId =
                    parseItemId(request);

            int quantity =
                    parseQuantity(request);

            validateQuantity(
                    quantity);

            ItemMaster item =
                    validateItem(itemId);

            processPurchase(
                    request,
                    response,
                    session,
                    loginPlayer,
                    item,
                    quantity);

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "error",
                    "数値変換エラーが発生しました");

            response.sendRedirect(
                    "ShopServlet");

        } catch (IllegalArgumentException e) {

            session.setAttribute(
                    "error",
                    e.getMessage());

            response.sendRedirect(
                    "ShopServlet");

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    "error",
                    "購入処理中にエラーが発生しました");

            response.sendRedirect(
                    "ShopServlet");
        }
    }

    private Player getLoginPlayer(
            HttpServletRequest request) {

        HttpSession session =
                request.getSession();

        return (Player) session.getAttribute(
                LOGIN_PLAYER);
    }

    private void loadShopData(
            HttpServletRequest request,
            Player player) {

        ItemBoxDAO itemBoxDAO =
                new ItemBoxDAO();

        ItemMasterDAO itemMasterDAO =
                new ItemMasterDAO();

        ShopDAO shopDAO =
                new ShopDAO();

        String itemType =
                request.getParameter(
                        "itemType");

        String sort =
                request.getParameter(
                        "sort");

        List<ItemMaster> itemList =
                getItemList(
                        itemMasterDAO,
                        itemType,
                        sort);

        Map<Integer, Integer> priceMap =
                new HashMap<>();

        Map<Integer, Integer> amountMap =
                new HashMap<>();

        for (ItemMaster item : itemList) {

            priceMap.put(
                    item.getItemID(),
                    shopDAO.getPrice(
                            item.getItemID()));

            amountMap.put(
                    item.getItemID(),
                    itemBoxDAO.getQuantity(
                            player.getPlayerId(),
                            item.getItemID()));
        }

        request.setAttribute(
                LOGIN_PLAYER,
                player);

        request.setAttribute(
                "itemType",
                itemType);

        request.setAttribute(
                "itemList",
                itemList);

        request.setAttribute(
                "priceMap",
                priceMap);

        request.setAttribute(
                "amountMap",
                amountMap);

        request.setAttribute(
                "ticketCount",
                itemBoxDAO.getGachaTicketCount(
                        player.getPlayerId()));

        request.setAttribute(
                "itemCount",
                itemBoxDAO.getTotalItemCount(
                        player.getPlayerId()));
    }

    private List<ItemMaster> getItemList(
            ItemMasterDAO itemMasterDAO,
            String itemType,
            String sort) {

        if ("price".equals(sort)) {

            return itemMasterDAO.findAllOrderByPrice();
        }

        if ("rarity".equals(sort)) {

            return itemMasterDAO.findAllOrderByRarity();
        }

        if (itemType == null ||
                "all".equals(itemType)) {

            return itemMasterDAO.findAll();
        }

        return itemMasterDAO.findByType(
                itemType);
    }

    private int parseItemId(
            HttpServletRequest request) {

        String itemIdStr =
                request.getParameter(
                        "itemId");

        if (itemIdStr == null ||
                itemIdStr.isEmpty()) {

            throw new IllegalArgumentException(
                    "不正なリクエストです");
        }

        return Integer.parseInt(
                itemIdStr);
    }

    private int parseQuantity(
            HttpServletRequest request) {

        String quantityStr =
                request.getParameter(
                        "quantity");

        if (quantityStr == null ||
                quantityStr.isEmpty()) {

            throw new IllegalArgumentException(
                    "不正なリクエストです");
        }

        return Integer.parseInt(
                quantityStr);
    }

    private void validateQuantity(
            int quantity) {

        if (quantity <= 0 ||
                quantity > MAX_PURCHASE_QUANTITY) {

            throw new IllegalArgumentException(
                    "購入数は1～99個で入力してください");
        }
    }

    private ItemMaster validateItem(
            int itemId) {

        ItemMaster item =
                new ItemMasterDAO().findById(
                        itemId);

        if (item == null) {

            throw new IllegalArgumentException(
                    "存在しないアイテムです");
        }

        return item;
    }

    private void processPurchase(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session,
            Player player,
            ItemMaster item,
            int quantity)
            throws ServletException, IOException {

        ShopDAO shopDAO =
                new ShopDAO();

        boolean result =
                shopDAO.buyItem(
                        player.getPlayerId(),
                        item.getItemID(),
                        quantity);

        if (result) {

            Player latestPlayer =
                    new PlayerDAO().findById(
                            player.getPlayerId());

            session.setAttribute(
                    LOGIN_PLAYER,
                    latestPlayer);
        }

        request.setAttribute(
                "result",
                result);

        request.setAttribute(
                "totalPrice",
                shopDAO.getPrice(
                        item.getItemID())
                        * quantity);

        request.setAttribute(
                "item",
                item);

        request.setAttribute(
                "quantity",
                quantity);

        request.setAttribute(
                "currentAmount",
                new ItemBoxDAO().getQuantity(
                        player.getPlayerId(),
                        item.getItemID()));

        forward(
                request,
                response,
                SHOP_RESULT_JSP);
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