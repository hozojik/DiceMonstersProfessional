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

import dao.EquipmentBoxDAO;
import dao.ItemBoxDAO;
import dao.PlayerDAO;
import model.EquipmentMaster;
import model.ItemBox;
import model.KozinMonster;
import model.Player;

@WebServlet("/InventoryServlet")
public class InventoryServlet extends HttpServlet {

    private static final String LOGIN_PLAYER =
            "loginPlayer";

    private static final String INVENTORY_JSP =
            "/shop/inventory.jsp";

    private static final String LOGIN_SERVLET =
            "LoginServlet";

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

        setInventoryData(
                request,
                loginPlayer);

        forward(
                request,
                response,
                INVENTORY_JSP);
    }

    private Player getLoginPlayer(
            HttpServletRequest request) {

        HttpSession session =
                request.getSession();

        return (Player) session.getAttribute(
                LOGIN_PLAYER);
    }

    private void setInventoryData(
            HttpServletRequest request,
            Player loginPlayer) {

        PlayerDAO playerDAO =
                new PlayerDAO();

        // DBから最新のプレイヤー情報を取得
        loginPlayer =
                playerDAO.findById(
                        loginPlayer.getPlayerId());

        // セッションも更新
        request.getSession().setAttribute(
                LOGIN_PLAYER,
                loginPlayer);

        int playerId =
                loginPlayer.getPlayerId();

        List<ItemBox> itemList =
                getItemList(playerId);

        List<EquipmentMaster> equipmentList =
                getEquipmentList(playerId);

        Map<Integer, KozinMonster> equippedMonsterMap =
                createEquippedMonsterMap(
                        equipmentList);

        boolean sellMode =
                isSellMode(request);

        request.setAttribute(
                "sellMode",
                sellMode);

        request.setAttribute(
                LOGIN_PLAYER,
                loginPlayer);

        request.setAttribute(
                "itemList",
                itemList);

        request.setAttribute(
                "equipmentList",
                equipmentList);

        request.setAttribute(
                "equippedMonsterMap",
                equippedMonsterMap);
    }

    private List<ItemBox> getItemList(
            int playerId) {

        ItemBoxDAO itemBoxDAO =
                new ItemBoxDAO();

        return itemBoxDAO.findByPlayerId(
                playerId);
    }

    private List<EquipmentMaster> getEquipmentList(
            int playerId) {

        EquipmentBoxDAO equipmentBoxDAO =
                new EquipmentBoxDAO();

        return equipmentBoxDAO.findByPlayerId(
                playerId);
    }

    private Map<Integer, KozinMonster>
    createEquippedMonsterMap(
            List<EquipmentMaster> equipmentList) {

        Map<Integer, KozinMonster> equippedMonsterMap =
                new HashMap<>();

        EquipmentBoxDAO equipmentBoxDAO =
                new EquipmentBoxDAO();

        for (EquipmentMaster equipment
                : equipmentList) {

            KozinMonster equippedMonster =
                    equipmentBoxDAO
                            .findEquippedMonster(
                                    equipment.getEquipmentboxID());

            equippedMonsterMap.put(
                    equipment.getEquipmentboxID(),
                    equippedMonster);
        }

        return equippedMonsterMap;
    }

    private boolean isSellMode(
            HttpServletRequest request) {

        return "true".equals(
                request.getParameter(
                        "sellMode"));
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