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

import dao.EquipmentBoxDAO;
import dao.EquipmentGachaDAO;
import dao.ItemBoxDAO;
import dao.PlayerDAO;
import model.EquipmentMaster;
import model.Player;

@WebServlet("/EquipmentGachaServlet")
public class EquipmentGachaServlet extends HttpServlet {

    /**
     * ガチャ画面表示
     */
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        HttpSession session =
                request.getSession();

        Player player =
                (Player) session.getAttribute(
                        "loginPlayer");

        if (player != null) {

            setPlayerInfo(
                    request,
                    player);
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "/equipment/equipmentGachaTop.jsp");

        dispatcher.forward(
                request,
                response);
    }

    /**
     * プレイヤー情報をJSPへ渡す
     */
    private void setPlayerInfo(
            HttpServletRequest request,
            Player player) {

        PlayerDAO playerDAO =
                new PlayerDAO();

        ItemBoxDAO itemBoxDAO =
                new ItemBoxDAO();

        request.setAttribute(
                "currentGold",
                playerDAO.getGold(
                        player.getPlayerId()));

        request.setAttribute(
                "ticketCount",
                itemBoxDAO.getEquipmentTicketCount(
                        player.getPlayerId()));
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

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

        String mode =
                request.getParameter(
                        "mode");

        EquipmentGachaDAO gachaDAO =
                new EquipmentGachaDAO();

        EquipmentBoxDAO boxDAO =
                new EquipmentBoxDAO();

        ItemBoxDAO itemDAO =
                new ItemBoxDAO();

        PlayerDAO playerDAO =
                new PlayerDAO();
        
        
        // 単発ガチャ
        if ("single".equals(mode)) {

            if (itemDAO.getEquipmentTicketCount(
                    playerID) > 0) {

                itemDAO.useItem(
                        playerID,
                        3,
                        1);

            } else if (playerDAO.getGold(
                    playerID) >= 1000) {

                playerDAO.useGold(
                        playerID,
                        1000);

            } else {

                request.setAttribute(
                        "message",
                        "装備ガチャ券または1000Gが必要です");

                setPlayerInfo(
                        request,
                        player);

                request.getRequestDispatcher(
                        "/equipment/equipmentGachaTop.jsp")
                        .forward(
                                request,
                                response);

                return;
            }

            EquipmentMaster equipment =
                    gachaDAO.executeGacha();

            if (equipment == null) {

                request.setAttribute(
                        "message",
                        "装備データが存在しません");

                setPlayerInfo(
                        request,
                        player);

                request.getRequestDispatcher(
                        "/equipment/equipmentGachaTop.jsp")
                        .forward(
                                request,
                                response);

                return;
            }

            boxDAO.addEquipment(
                    playerID,
                    equipment.getEquipmentID());

            request.setAttribute(
                    "equipment",
                    equipment);

            request.getRequestDispatcher(
                    "/equipment/equipmentResult.jsp")
                    .forward(
                            request,
                            response);

            return;
        }

        // 10連ガチャ
        if ("ten".equals(mode)) {

            if (itemDAO.getEquipmentTicketCount(
                    playerID) >= 10) {

                itemDAO.useItem(
                        playerID,
                        3,
                        10);

            } else if (playerDAO.getGold(
                    playerID) >= 10000) {

                playerDAO.useGold(
                        playerID,
                        10000);

            } else {

                request.setAttribute(
                        "message",
                        "装備ガチャ券10枚または10000Gが必要です");

                setPlayerInfo(
                        request,
                        player);

                request.getRequestDispatcher(
                        "/equipment/equipmentGachaTop.jsp")
                        .forward(
                                request,
                                response);

                return;
            }

            List<EquipmentMaster> list =
                    gachaDAO.executeTenGacha();

            for (EquipmentMaster equipment
                    : list) {

                boxDAO.addEquipment(
                        playerID,
                        equipment.getEquipmentID());
            }

            boolean hasUltraRare =
                    false;

            for (EquipmentMaster equipment
                    : list) {

                if (equipment.getRarity()
                        >= 5) {

                    hasUltraRare =
                            true;

                    break;
                }
            }

            request.setAttribute(
                    "hasUltraRare",
                    hasUltraRare);

            request.setAttribute(
                    "equipmentList",
                    list);

            request.getRequestDispatcher(
                    "/equipment/equipmentTenResult.jsp")
                    .forward(
                            request,
                            response);

            return;
        }

        response.sendRedirect(
                "EquipmentGachaServlet");
    }
}

