package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.EquipmentBoxDAO;
import dao.MonsterboxDAO;
import model.EquipmentMaster;
import model.KozinMonster;
import model.Player;

@WebServlet("/EquipmentSelectServlet")
public class EquipmentSelectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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

            String monsterBoxIdStr =
                    request.getParameter(
                            "monsterBoxId");

            if (monsterBoxIdStr == null ||
                monsterBoxIdStr.isEmpty()) {

                session.setAttribute(
                        "error",
                        "モンスターが正しく選択されていません");

                response.sendRedirect(
                        "MonsterListServlet");

                return;
            }

            int monsterBoxId =
                    Integer.parseInt(
                            monsterBoxIdStr);

            MonsterboxDAO monsterDAO =
                    new MonsterboxDAO();

            KozinMonster monster =
                    monsterDAO.findBattleMonster(
                            monsterBoxId);

            if (monster == null ||
                monster.getPlayerId()
                != player.getPlayerId()) {

                session.setAttribute(
                        "error",
                        "不正な操作です");

                response.sendRedirect(
                        "MonsterListServlet");

                return;
            }

            EquipmentBoxDAO dao =
                    new EquipmentBoxDAO();

            String sort =
                    request.getParameter(
                            "sort");

            List<EquipmentMaster> equipmentList;

            if ("atk".equals(sort)) {

                equipmentList =
                        dao.findByPlayerIdOrderByAtk(
                                player.getPlayerId(),
                                0,
                                9999);

            } else if ("hp".equals(sort)) {

                equipmentList =
                        dao.findByPlayerIdOrderByHp(
                                player.getPlayerId(),
                                0,
                                9999);

            } else {

                equipmentList =
                        dao.findByPlayerId(
                                player.getPlayerId());
            }

            if (equipmentList == null) {

                equipmentList =
                        new ArrayList<>();
            }

            List<EquipmentMaster> availableList =
                    new ArrayList<>();

            for (EquipmentMaster equipment
                    : equipmentList) {

                if (!dao.isUsedEquipment(
                        equipment.getEquipmentboxID())) {

                    availableList.add(
                            equipment);
                }
            }

            request.setAttribute(
                    "monsterBoxId",
                    monsterBoxId);

            request.setAttribute(
                    "equipmentList",
                    availableList);

            request.setAttribute(
                    "sort",
                    sort);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher(
                            "/equipment/equipmentSelect.jsp");

            dispatcher.forward(
                    request,
                    response);

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "error",
                    "不正なリクエストが送信されました");

            response.sendRedirect(
                    "MonsterListServlet");

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    "error",
                    "システムエラーが発生しました");

            response.sendRedirect(
                    "MonsterListServlet");
        }
    }
}