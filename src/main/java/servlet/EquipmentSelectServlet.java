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

    private static final String LOGIN_PLAYER =
            "loginPlayer";

    private static final String ERROR =
            "error";

    private static final String LOGIN_SERVLET =
            "LoginServlet";

    private static final String MONSTER_LIST_SERVLET =
            "MonsterListServlet";

    private static final String EQUIPMENT_SELECT_JSP =
            "/equipment/equipmentSelect.jsp";

    private static final String PARAM_MONSTER_BOX_ID =
            "monsterBoxId";

    private static final String PARAM_SORT =
            "sort";

    private static final String SORT_ATK =
            "atk";

    private static final String SORT_HP =
            "hp";

    private static final int FIRST_PAGE = 0;

    private static final int MAX_COUNT = 9999;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player loginPlayer =
                getLoginPlayer(session);

        if (loginPlayer == null) {

            response.sendRedirect(
                    LOGIN_SERVLET);

            return;
        }

        try {

            int monsterBoxId =
                    getMonsterBoxId(request);

            KozinMonster monster =
                    getMonster(
                            monsterBoxId,
                            loginPlayer);

            if (monster == null) {

                redirectError(
                        session,
                        response,
                        "不正な操作です");

                return;
            }

            String sort =
                    request.getParameter(
                            PARAM_SORT);

            List<EquipmentMaster> equipmentList =
                    getEquipmentList(
                            loginPlayer.getPlayerId(),
                            sort);

            List<EquipmentMaster> availableList =
                    createAvailableList(
                            equipmentList);

            request.setAttribute(
                    PARAM_MONSTER_BOX_ID,
                    monsterBoxId);

            request.setAttribute(
                    "equipmentList",
                    availableList);

            request.setAttribute(
                    PARAM_SORT,
                    sort);

            forward(
                    request,
                    response,
                    EQUIPMENT_SELECT_JSP);

        } catch (NumberFormatException e) {

            redirectError(
                    session,
                    response,
                    "不正なリクエストが送信されました");

        } catch (IllegalArgumentException e) {

            redirectError(
                    session,
                    response,
                    e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();

            redirectError(
                    session,
                    response,
                    "システムエラーが発生しました");
        }
    }

    private Player getLoginPlayer(
            HttpSession session) {

        return (Player)
                session.getAttribute(
                        LOGIN_PLAYER);
    }

    private int getMonsterBoxId(
            HttpServletRequest request) {

        String monsterBoxIdStr =
                request.getParameter(
                        PARAM_MONSTER_BOX_ID);

        if (monsterBoxIdStr == null ||
                monsterBoxIdStr.isEmpty()) {

            throw new IllegalArgumentException(
                    "モンスターが正しく選択されていません");
        }

        return Integer.parseInt(
                monsterBoxIdStr);
    }

    private KozinMonster getMonster(
            int monsterBoxId,
            Player player) {

        MonsterboxDAO monsterDAO =
                new MonsterboxDAO();

        KozinMonster monster =
                monsterDAO.findBattleMonster(
                        monsterBoxId,
                        player.getPlayerId());

        if (monster == null ||
                monster.getPlayerId()
                != player.getPlayerId()) {

            return null;
        }

        return monster;
    }

    private List<EquipmentMaster> getEquipmentList(
            int playerId,
            String sort) {

        EquipmentBoxDAO dao =
                new EquipmentBoxDAO();

        List<EquipmentMaster> equipmentList;

        if (SORT_ATK.equals(sort)) {

            equipmentList =
                    dao.findByPlayerIdOrderByAtk(
                            playerId,
                            FIRST_PAGE,
                            MAX_COUNT);

        } else if (SORT_HP.equals(sort)) {

            equipmentList =
                    dao.findByPlayerIdOrderByHp(
                            playerId,
                            FIRST_PAGE,
                            MAX_COUNT);

        } else {

            equipmentList =
                    dao.findByPlayerId(
                            playerId);
        }

        if (equipmentList == null) {

            equipmentList =
                    new ArrayList<>();
        }

        return equipmentList;
    }

    private List<EquipmentMaster>
    createAvailableList(
            List<EquipmentMaster> equipmentList) {

        EquipmentBoxDAO dao =
                new EquipmentBoxDAO();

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

        return availableList;
    }

    private void redirectError(
            HttpSession session,
            HttpServletResponse response,
            String message)
            throws IOException {

        session.setAttribute(
                ERROR,
                message);

        response.sendRedirect(
                MONSTER_LIST_SERVLET);
    }

    private void forward(
            HttpServletRequest request,
            HttpServletResponse response,
            String jsp)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        jsp);

        dispatcher.forward(
                request,
                response);
    }
}