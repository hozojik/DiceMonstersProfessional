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
import model.EquipmentMaster;
import model.Player;

@WebServlet("/EquipmentInventoryServlet")
public class EquipmentInventoryServlet
        extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String LOGIN_PLAYER =
            "loginPlayer";

    private static final String MESSAGE =
            "message";

    private static final String ERROR =
            "error";

    private static final String LOGIN_SERVLET =
            "LoginServlet";

    private static final String MONSTER_LIST_SERVLET =
            "MonsterListServlet";

    private static final String EQUIPMENT_LIST_JSP =
            "/equipment/equipmentList.jsp";

    private static final int LIMIT =
            20;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player loginPlayer =
                getLoginPlayer(
                        session);

        if (loginPlayer == null) {

            response.sendRedirect(
                    LOGIN_SERVLET);

            return;
        }

        setMessage(
                request,
                session);

        try {

            boolean sellMode =
                    isSellMode(
                            request);

            int currentPage =
                    getCurrentPage(
                            request);

            int offset =
                    getOffset(
                            currentPage);

            EquipmentBoxDAO equipmentBoxDAO =
                    new EquipmentBoxDAO();

            String sort =
                    request.getParameter(
                            "sort");

            List<EquipmentMaster> equipmentList =
                    getEquipmentList(
                            equipmentBoxDAO,
                            loginPlayer,
                            sort,
                            offset);

            // 追加ここから
            for (EquipmentMaster equipment : equipmentList) {

                equipment.setEquippedMonster(
                        equipmentBoxDAO.findEquippedMonster(
                                equipment.getEquipmentboxID()));
            }
            // 追加ここまで

            int totalPage =
                    getTotalPage(
                            equipmentBoxDAO,
                            loginPlayer);

            setRequestAttributes(
                    request,
                    equipmentList,
                    currentPage,
                    totalPage,
                    sellMode,
                    sort);

            forward(
                    request,
                    response);

        } catch (NumberFormatException e) {

            session.setAttribute(
                    ERROR,
                    "ページ指定が不正です");

            response.sendRedirect(
                    MONSTER_LIST_SERVLET);

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    ERROR,
                    "装備一覧の読み込みに失敗しました");

            response.sendRedirect(
                    MONSTER_LIST_SERVLET);
        }
    }

    /**
     * ログインプレイヤー取得
     */
    private Player getLoginPlayer(
            HttpSession session) {

        return (Player)
                session.getAttribute(
                        LOGIN_PLAYER);
    }

    /**
     * メッセージ表示
     */
    private void setMessage(
            HttpServletRequest request,
            HttpSession session) {

        String message =
                (String) session.getAttribute(
                        MESSAGE);

        if (message != null) {

            request.setAttribute(
                    MESSAGE,
                    message);

            session.removeAttribute(
                    MESSAGE);
        }
    }

    /**
     * 売却モード判定
     */
    private boolean isSellMode(
            HttpServletRequest request) {

        return "true".equals(
                request.getParameter(
                        "sellMode"));
    }

    /**
     * 現在ページ取得
     */
    private int getCurrentPage(
            HttpServletRequest request) {

        String pageStr =
                request.getParameter(
                        "page");

        if (pageStr == null ||
                pageStr.isEmpty()) {

            return 1;
        }

        return Integer.parseInt(
                pageStr);
    }

    /**
     * オフセット取得
     */
    private int getOffset(
            int currentPage) {

        return (currentPage - 1)
                * LIMIT;
    }

    /**
     * ソート条件に応じた装備取得
     */
    private List<EquipmentMaster>
    getEquipmentList(

            EquipmentBoxDAO dao,

            Player player,

            String sort,

            int offset) {

        if ("atk".equals(sort)) {

            return dao.findByPlayerIdOrderByAtk(
                    player.getPlayerId(),
                    offset,
                    LIMIT);
        }

        if ("hp".equals(sort)) {

            return dao.findByPlayerIdOrderByHp(
                    player.getPlayerId(),
                    offset,
                    LIMIT);
        }

        return dao.findByPlayerId(
                player.getPlayerId(),
                offset,
                LIMIT);
    }

    /**
     * 総ページ数取得
     */
    private int getTotalPage(
            EquipmentBoxDAO dao,
            Player player) {

        int totalCount =
                dao.getCount(
                        player.getPlayerId());

        return (int) Math.ceil(
                (double) totalCount
                        / LIMIT);
    }

    /**
     * リクエスト属性設定
     */
    private void setRequestAttributes(

            HttpServletRequest request,

            List<EquipmentMaster> equipmentList,

            int currentPage,

            int totalPage,

            boolean sellMode,

            String sort) {

        request.setAttribute(
                "sellMode",
                sellMode);

        request.setAttribute(
                "currentPage",
                currentPage);

        request.setAttribute(
                "totalPage",
                totalPage);


        request.setAttribute(
                "equipmentList",
                equipmentList);

        request.setAttribute(
                "sort",
                sort);
    }

    /**
     * JSPへ遷移
     */
    private void forward(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        EQUIPMENT_LIST_JSP);

        dispatcher.forward(
                request,
                response);
    }
}