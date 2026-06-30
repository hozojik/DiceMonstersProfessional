package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/EquipServlet")
public class EquipServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String LOGIN_PLAYER =
            "loginPlayer";

    private static final String ERROR =
            "error";

    private static final String LOGIN_SERVLET =
            "LoginServlet";

    private static final String MONSTER_LIST_SERVLET =
            "MonsterListServlet";

    private static final String MONSTER_DETAIL_SERVLET =
            "MonsterDetailServlet?monsterBoxId=";

    private static final String PARAM_MONSTER_BOX_ID =
            "monsterBoxId";

    private static final String PARAM_EQUIPMENT_BOX_ID =
            "equipmentboxID";

    @Override
    protected void doPost(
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

        int monsterBoxId = 0;

        try {

            monsterBoxId =
                    getParameterAsInt(
                            request,
                            PARAM_MONSTER_BOX_ID);

            int equipmentBoxId =
                    getParameterAsInt(
                            request,
                            PARAM_EQUIPMENT_BOX_ID);

            MonsterboxDAO monsterboxDAO =
                    new MonsterboxDAO();

            KozinMonster monster =
                    monsterboxDAO.findBattleMonster(
                            monsterBoxId,
                            loginPlayer.getPlayerId());

            if (!isOwner(
                    monster,
                    loginPlayer)) {

                setError(
                        session,
                        "不正な操作です");

                response.sendRedirect(
                        MONSTER_LIST_SERVLET);

                return;
            }

            if (!monsterboxDAO.equipEquipment(
                    monsterBoxId,
                    equipmentBoxId,
                    loginPlayer.getPlayerId())) {

                setError(
                        session,
                        "装備の装着に失敗しました");
            }

            redirectMonsterDetail(
                    response,
                    monsterBoxId);

        } catch (NumberFormatException e) {

            setError(
                    session,
                    "不正な値が送信されました");

            response.sendRedirect(
                    MONSTER_LIST_SERVLET);

        } catch (IllegalArgumentException e) {

            setError(
                    session,
                    e.getMessage());

            redirectMonsterDetail(
                    response,
                    monsterBoxId);

        } catch (Exception e) {

            e.printStackTrace();

            setError(
                    session,
                    "システムエラーが発生しました");

            redirectMonsterDetail(
                    response,
                    monsterBoxId);
        }
    }

    private Player getLoginPlayer(
            HttpSession session) {

        return (Player)
                session.getAttribute(
                        LOGIN_PLAYER);
    }

    private int getParameterAsInt(
            HttpServletRequest request,
            String parameterName) {

        String value =
                request.getParameter(
                        parameterName);

        if (value == null ||
                value.isEmpty()) {

            throw new IllegalArgumentException(
                    "パラメータが不足しています");
        }

        return Integer.parseInt(
                value);
    }

    private boolean isOwner(
            KozinMonster monster,
            Player player) {

        return monster != null &&
                monster.getPlayerId()
                == player.getPlayerId();
    }

    private void setError(
            HttpSession session,
            String message) {

        session.setAttribute(
                ERROR,
                message);
    }

    private void redirectMonsterDetail(
            HttpServletResponse response,
            int monsterBoxId)
            throws IOException {

        response.sendRedirect(
                MONSTER_DETAIL_SERVLET
                        + monsterBoxId);
    }
}