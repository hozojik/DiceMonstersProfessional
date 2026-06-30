package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.EquipmentBoxDAO;
import dao.PlayerDAO;
import model.EquipmentMaster;
import model.Player;

@WebServlet("/EquipmentSellServlet")
public class EquipmentSellServlet extends HttpServlet {
private static final long serialVersionUID = 1L;

@Override
protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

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

    try {

        int equipmentboxID =
                Integer.parseInt(
                        request.getParameter(
                                "equipmentboxID"));

        EquipmentBoxDAO boxDAO =
                new EquipmentBoxDAO();

        PlayerDAO playerDAO =
                new PlayerDAO();

        EquipmentMaster equipment =
                null;

        for (EquipmentMaster e :
                boxDAO.findByPlayerId(
                        player.getPlayerId())) {

            if (e.getEquipmentboxID()
                    == equipmentboxID) {

                equipment = e;
                break;
            }
        }

        if (equipment == null) {

            request.setAttribute(
                    "result",
                    false);

            request.setAttribute(
                    "error",
                    "対象の装備が見つかりませんでした");

            request.getRequestDispatcher(
                    "/equipment/equipmentSellResult.jsp")
                   .forward(
                       request,
                       response);

            return;
        }

        if (boxDAO.isUsedEquipment(
                equipmentboxID)) {

            request.setAttribute(
                    "result",
                    false);

            request.setAttribute(
                    "error",
                    "装備中のため売却できません");

            request.getRequestDispatcher(
                    "/equipment/equipmentSellResult.jsp")
                   .forward(
                       request,
                       response);

            return;
        }

        boolean result =
                boxDAO.deleteEquipment(
                        equipmentboxID);

        if (result) {

            playerDAO.addGold(
                    player.getPlayerId(),
                    equipment.getSellPrice());

            Player latestPlayer =
                    playerDAO.findById(
                            player.getPlayerId());

            session.setAttribute(
                    "loginPlayer",
                    latestPlayer);

            request.setAttribute(
                    "result",
                    true);

            request.setAttribute(
                    "equipmentName",
                    equipment.getEquipmentName());
            
            request.setAttribute(
                    "rarity",
                    equipment.getRarity());

            request.setAttribute(
                    "sellPrice",
                    equipment.getSellPrice());

            request.setAttribute(
                    "currentGold",
                    latestPlayer.getGold());

        } else {

            request.setAttribute(
                    "result",
                    false);

            request.setAttribute(
                    "error",
                    "売却に失敗しました");
        }

    } catch (NumberFormatException e) {

        request.setAttribute(
                "result",
                false);

        request.setAttribute(
                "error",
                "不正な値が送信されました");

    } catch (Exception e) {

        e.printStackTrace();

        request.setAttribute(
                "result",
                false);

        request.setAttribute(
                "error",
                "システムエラーが発生しました");
    }

    request.getRequestDispatcher(
            "/equipment/equipmentSellResult.jsp")
           .forward(
               request,
               response);
}

}
